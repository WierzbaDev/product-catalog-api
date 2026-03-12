package com.wierzbadev.demo.product.infrastructure.rest.requests;

import jakarta.validation.constraints.NotBlank;

public record CreateProducerRequest(
        @NotBlank(message = "Producer's name must not be empty")
        String name,

        @NotBlank(message = "Producer's country must not be empty")
        String country
) {
}
