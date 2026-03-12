package com.wierzbadev.demo.product.infrastructure.rest.requests;

import java.util.Map;
import java.util.UUID;

public record CreateProductRequest(

        String name,
        UUID producerId,
        Map<String, String> attributes
) {
}
