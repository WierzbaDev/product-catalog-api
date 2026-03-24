package com.wierzbadev.demo.product.application.analytics;

import com.wierzbadev.demo.product.application.dto.*;
import com.wierzbadev.demo.product.infrastructure.entity.ProducerEntity;
import com.wierzbadev.demo.product.infrastructure.entity.ProductAttributeEntity;
import com.wierzbadev.demo.product.infrastructure.entity.ProductEntity;
import com.wierzbadev.demo.product.infrastructure.persistence.repository.SpringProducerRepository;
import com.wierzbadev.demo.product.infrastructure.persistence.repository.SpringProductAttributeRepository;
import com.wierzbadev.demo.product.infrastructure.persistence.repository.SpringProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.*;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

// Business context:
// A product catalog company needs a producer analytics dashboard that provides insights into producer activity.
// The system should identify high-value producers, detect inactive producers who need reactivation campaigns,
// segment producers by behavior patterns, and automatically send promotional emails to inactive producers.
// The marketing team complains that generating producer analytics reports takes too long (sometimes over 5 minutes)
// and the system occasionally crashes or becomes unresponsive. The database has grown to contain:
//
// 500,000+ producers
// 2,000,000+ products
// 5,000,000+ product attributes
//
// Task:
// Analyze the provided Java code and identify all performance issues, architectural concerns, and potential system stability problems.
// Propose specific solutions for each issue you find.

@Service
public class ProducerAnalyticsService {

    @Autowired
    private SpringProducerRepository producerRepository;

    @Autowired
    private SpringProductRepository productRepository;

    @Autowired
    private SpringProductAttributeRepository productAttributeRepository;

    @Autowired
    private EmailService emailService;

    @Autowired
    private LogService logService;

    private static Map<String, ProducerAnalyticsDTO> reportCache = new HashMap<>();

    @Transactional
    public ProducerAnalyticsDTO generateProducerAnalytics() {
        List<ProducerEntity> allProducers = producerRepository.findAll();
        List<ProductEntity> allProducts = productRepository.findAll();
        List<ProductAttributeEntity> allAttributes = productAttributeRepository.findAll();

        ProducerAnalyticsDTO analytics = new ProducerAnalyticsDTO();
        analytics.setHighValueProducers(findHighValueProducers(allProducers, allProducts, allAttributes));
        analytics.setInactiveProducers(findInactiveProducers(allProducers, allProducts));
        analytics.setProducerSegments(analyzeProducerSegments(allProducers, allProducts, allAttributes));

        sendReactivationEmails(analytics.getInactiveProducers());
        logDetailedAnalytics(allProducers, allProducts);

        reportCache.put("latest_report", analytics);

        return analytics;
    }

    private List<ProducerSummary> findHighValueProducers(List<ProducerEntity> producers,
                                                         List<ProductEntity> products,
                                                         List<ProductAttributeEntity> attributes) {
        List<ProducerSummary> result = new ArrayList<>();

        for (ProducerEntity producer : producers) {
            BigDecimal totalRevenue = BigDecimal.ZERO;
            int totalProducts = 0;

            for (ProductEntity product : products) {
                if (product.getProducer().getId().equals(producer.getId())) {
                    totalProducts++;

                    for (ProductAttributeEntity attribute : attributes) {
                        if (attribute.getProduct().getId().equals(product.getId())) {
                            totalRevenue = totalRevenue.add(new BigDecimal(attribute.getValue()));
                        }
                    }
                }
            }

            if (totalRevenue.compareTo(new BigDecimal("1000")) > 0) {
                ProducerSummary ps = new ProducerSummary();
                ps.setProducerId(producer.getId());
                ps.setProducerName(producer.getName());
                ps.setTotalRevenue(totalRevenue);
                ps.setTotalProducts(totalProducts);
                ps.setProducerSince(producer.getRegisteredAt());
                result.add(ps);
            }
        }

        for (int i = 0; i < result.size() - 1; i++) {
            for (int j = i + 1; j < result.size(); j++) {
                if (result.get(i).getTotalRevenue().compareTo(result.get(j).getTotalRevenue()) < 0) {
                    ProducerSummary temp = result.get(i);
                    result.set(i, result.get(j));
                    result.set(j, temp);
                }
            }
        }

        return result.size() > 50 ? result.subList(0, 50) : result;
    }

    private List<ProducerSummary> findInactiveProducers(List<ProducerEntity> producers,
                                                         List<ProductEntity> products) {
        List<ProducerSummary> inactive = new ArrayList<>();
        Date sixMonthsAgo = new Date(System.currentTimeMillis() - (6L * 30 * 24 * 60 * 60 * 1000));

        for (ProducerEntity producer : producers) {
            Date lastProductDate = null;
            int totalProducts = 0;

            for (ProductEntity product : products) {
                if (product.getProducer().getId().equals(producer.getId())) {
                    totalProducts++;
                    if (lastProductDate == null || product.getCreatedAt().after(lastProductDate)) {
                        lastProductDate = product.getCreatedAt();
                    }
                }
            }

            if (totalProducts == 0 || (lastProductDate != null && lastProductDate.before(sixMonthsAgo))) {
                ProducerSummary ps = new ProducerSummary();
                ps.setProducerId(producer.getId());
                ps.setProducerName(producer.getName());
                ps.setLastProductDate(lastProductDate);
                ps.setTotalProducts(totalProducts);
                inactive.add(ps);
            }
        }

        return inactive;
    }

    private List<ProducerSegment> analyzeProducerSegments(List<ProducerEntity> producers,
                                                           List<ProductEntity> products,
                                                           List<ProductAttributeEntity> attributes) {
        Map<String, List<ProducerSummary>> segments = new HashMap<>();

        for (ProducerEntity producer : producers) {
            int productCount = 0;
            BigDecimal totalRevenue = new BigDecimal(0.0);

            for (ProductEntity product : products) {
                if (product.getProducer().getId().equals(producer.getId())) {
                    productCount++;

                    for (ProductAttributeEntity attribute : attributes) {
                        if (attribute.getProduct().getId().equals(product.getId())) {
                            totalRevenue = totalRevenue.add(new BigDecimal(attribute.getValue()));
                        }
                    }
                }
            }

            String segment = determineProducerSegment(productCount, totalRevenue, producer.getRegisteredAt());

            ProducerSummary ps = new ProducerSummary();
            ps.setProducerId(producer.getId());
            ps.setProducerName(producer.getName());
            ps.setTotalProducts(productCount);
            ps.setTotalRevenue(totalRevenue);

            segments.computeIfAbsent(segment, k -> new ArrayList<>()).add(ps);
        }

        List<ProducerSegment> result = new ArrayList<>();
        for (Map.Entry<String, List<ProducerSummary>> entry : segments.entrySet()) {
            ProducerSegment segment = new ProducerSegment();
            segment.setSegmentName(entry.getKey());
            segment.setProducers(entry.getValue());
            segment.setProducerCount(entry.getValue().size());
            result.add(segment);
        }

        return result;
    }

    private String determineProducerSegment(int productCount, BigDecimal totalRevenue, Date registrationDate) {
        Date oneYearAgo = new Date(System.currentTimeMillis() - (365L * 24 * 60 * 60 * 1000));

        if (totalRevenue.compareTo(new BigDecimal("5000")) > 0 && productCount > 10) {
            return "VIP";
        } else if (totalRevenue.compareTo(new BigDecimal("1000")) > 0 && productCount > 5) {
            return "PREMIUM";
        } else if (registrationDate.after(oneYearAgo)) {
            return "NEW";
        } else {
            return "REGULAR";
        }
    }

    private void sendReactivationEmails(List<ProducerSummary> inactiveProducers) {
        for (ProducerSummary producer : inactiveProducers) {
            try {
                emailService.sendReactivationEmail(producer.getProducerId(), producer.getProducerName());
                Thread.sleep(100);
            } catch (Exception e) {
                System.err.println("Failed to send email to producer: " + producer.getProducerId());
            }
        }
    }

    private void logDetailedAnalytics(List<ProducerEntity> producers, List<ProductEntity> products) {
        ExecutorService executor = Executors.newFixedThreadPool(10);

        for (ProducerEntity producer : producers) {
            executor.submit(() -> {
                try {
                    calculateDetailedMetrics(producer, products);
                } catch (Exception e) {
                    throw new RuntimeException("error");
                }
            });
        }
    }

    private void calculateDetailedMetrics(ProducerEntity producer, List<ProductEntity> products) {
        List<String> metrics = new ArrayList<>();

        for (ProductEntity product : products) {
            if (product.getProducer().getId().equals(producer.getId())) {
                StringBuilder detailedLog = new StringBuilder();
                detailedLog.append("Producer: ").append(producer.getName());
                detailedLog.append(", Product: ").append(product.getId());
                detailedLog.append(", Name: ").append(product.getName());
                detailedLog.append(", Date: ").append(product.getCreatedAt());
                metrics.add(detailedLog.toString());
            }
        }

        logService.logMetrics(producer.getId(), metrics);
    }

    @Scheduled(fixedRate = 300000)
    public void generateScheduledReports() {
        generateProducerAnalytics();
    }
}
