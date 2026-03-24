package com.wierzbadev.demo.product.application.dto;

import lombok.Data;

import java.util.List;

@Data
public class ProducerSegment {
    private String segmentName;
    private List<ProducerSummary> producers;
    private int producerCount;
}
