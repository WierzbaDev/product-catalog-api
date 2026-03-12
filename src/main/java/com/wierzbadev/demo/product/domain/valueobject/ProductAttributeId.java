package com.wierzbadev.demo.product.domain.valueobject;

import java.util.UUID;

public record ProductAttributeId(UUID value) {

    public ProductAttributeId {
        if (value == null) {
            throw new IllegalArgumentException("Product attribute value cannot be null or empty");
        }
    }

    public static ProductAttributeId newId() {
        return new ProductAttributeId(UUID.randomUUID());
    }
}
