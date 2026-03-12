package com.wierzbadev.demo.product.application.producer;

public record CreateProducerCommand(
        String name,
        String country
) {
}
