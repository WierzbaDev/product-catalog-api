package com.wierzbadev.demo.product.application.product;

import java.util.UUID;

public record SearchProductsQuery(
        UUID producerID,
        String productName,
        String producerCountry,
        int page,
        int size
) {
}
