package com.wierzbadev.demo.product.application.product;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.Map;
import java.util.UUID;

public record CreateProductCommand(
        @NotBlank(message = "Product name must not be empty")
        String name,

        @NotNull(message = "ProducerId must not be null")
        UUID producerId,

        Map<String, String> attributes
) {
}
