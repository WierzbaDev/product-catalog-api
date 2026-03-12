package com.wierzbadev.demo.product.domain.valueobject;

public record ProducerName(String value) {

    public ProducerName {
        if (value == null || value.isBlank()) throw new IllegalArgumentException("ProducerName value cannot be null");

    }
}
