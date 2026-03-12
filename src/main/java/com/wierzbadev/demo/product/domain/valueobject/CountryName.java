package com.wierzbadev.demo.product.domain.valueobject;

public record CountryName(String name) {

    public CountryName {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Country name cannot be null or blank");
        }
    }
}
