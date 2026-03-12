package com.wierzbadev.demo.product.application.dto;

import java.util.UUID;

public record ProducerDto(
        UUID id,
        String name,
        String country
) {
}
