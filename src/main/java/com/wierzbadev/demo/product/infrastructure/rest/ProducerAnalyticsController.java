package com.wierzbadev.demo.product.infrastructure.rest;

import com.wierzbadev.demo.product.application.analytics.ProducerAnalyticsService;
import com.wierzbadev.demo.product.application.dto.ProducerAnalyticsDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/analytics/producers")
@RequiredArgsConstructor
public class ProducerAnalyticsController {

    private final ProducerAnalyticsService producerAnalyticsService;

    @GetMapping
    public ResponseEntity<ProducerAnalyticsDTO> getProducerAnalytics() {
        return ResponseEntity.ok(producerAnalyticsService.generateProducerAnalytics());
    }
}
