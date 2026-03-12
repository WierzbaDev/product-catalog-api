package com.wierzbadev.demo.product.infrastructure.rest.requests;

import jakarta.validation.constraints.NotBlank;

public record UpdateProducerRequest(
        @NotBlank
        String name,

        @NotBlank
        String country
) {
}
