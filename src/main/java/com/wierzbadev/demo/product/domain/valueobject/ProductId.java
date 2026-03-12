package com.wierzbadev.demo.product.domain.valueobject;

import java.util.UUID;

public record ProductId(UUID value) {

    public ProductId {
        if (value == null) throw new IllegalArgumentException("value cannot be null");
    }

    public static ProductId newId() {
        return new ProductId(UUID.randomUUID());
    }

    public static ProductId from(UUID value) {
        return new ProductId(value);
    }
}
