package com.wierzbadev.demo.product.domain;

import com.wierzbadev.demo.product.domain.valueobject.ProductId;
import com.wierzbadev.demo.product.domain.valueobject.ProductName;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.ArrayList;
import java.util.List;

@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class Product {

    private final ProductId id;
    private final ProductName name;
    private Producer producer;
    private List<ProductAttribute> attributes;

    public static Product create(
            ProductName name
    ) {
        return new Product(
                ProductId.newId(),
                name,
                null,
                new ArrayList<>()
        );
    }

    public void addProducer(Producer producer) {
        this.producer = producer;
    }

    public void addAttribute(ProductAttribute attribute) {
        boolean exists = attributes.stream().anyMatch(a -> a.equals(attribute));

        if (exists) throw new IllegalArgumentException("Attribute already exists");

        attributes.add(attribute);
    }

    public static Product restore(
            ProductId id,
            ProductName name,
            Producer producer,
            List<ProductAttribute> attributes
    ) {
        return new Product(id, name, producer, attributes);
    }
}
