package com.wierzbadev.demo.product.domain.valueobject;

import java.util.UUID;

public record ProducerId(UUID id) {

    public ProducerId {
        if (id == null) throw new IllegalArgumentException("ProducerId value cannot be null");
    }

    public static ProducerId newId() {
        return new ProducerId(UUID.randomUUID());
    }

    public static ProducerId from(UUID value) {
        return new ProducerId(value);
    }
}
