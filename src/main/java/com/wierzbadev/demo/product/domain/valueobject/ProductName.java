package com.wierzbadev.demo.product.domain.valueobject;

public record ProductName(String value) {
    public ProductName {
        if (value == null || value.isBlank()) throw new IllegalArgumentException("value cannot be null");
    }
}
