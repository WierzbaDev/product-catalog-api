package com.wierzbadev.demo.product.domain.valueobject;

public record AttributeName(String name) {
    public AttributeName {
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("name cannot be null or empty");
        }
    }
}
