package com.wierzbadev.demo.product.application.dto;

import java.util.Map;
import java.util.UUID;

public record ProductDto(
        UUID id,
        String name,
        String producer,
        Map<String, String> attributes
) {
}
