package com.wierzbadev.demo.product.application.producer;

public record UpdateProducerCommand(
        String name,
        String country
) {
}
