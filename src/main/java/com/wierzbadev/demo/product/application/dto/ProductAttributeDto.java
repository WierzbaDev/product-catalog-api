package com.wierzbadev.demo.product.application.dto;

import java.util.UUID;

public record ProductAttributeDto(
        UUID id,
        String name,
        String value
) {
}
