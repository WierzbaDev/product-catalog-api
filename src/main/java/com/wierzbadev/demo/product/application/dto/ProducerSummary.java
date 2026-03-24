package com.wierzbadev.demo.product.application.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;
import java.util.UUID;

@Data
public class ProducerSummary {
    private UUID producerId;
    private String producerName;
    private BigDecimal totalRevenue;
    private int totalProducts;
    private Date lastProductDate;
    private Date producerSince;
}
