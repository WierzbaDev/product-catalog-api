package com.wierzbadev.demo.product.domain.valueobject;

public record AttributeValue(String value) {

    public AttributeValue {
        if (value == null || value.isEmpty()) {
            throw new IllegalArgumentException("value cannot be null or empty");
        }
    }
}
