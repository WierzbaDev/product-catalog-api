package com.wierzbadev.demo.product.domain;

import com.wierzbadev.demo.product.domain.valueobject.AttributeName;
import com.wierzbadev.demo.product.domain.valueobject.AttributeValue;
import com.wierzbadev.demo.product.domain.valueobject.ProductAttributeId;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class ProductAttribute {

    private final ProductAttributeId id;

    private AttributeName name;

    private AttributeValue value;

    public void updateName(AttributeName newName) {
        this.name = newName;
    }

    public void updateValue(AttributeValue newValue) {
        this.value = newValue;
    }

    public static ProductAttribute create(
        AttributeName name,
        AttributeValue value
    ) {
        return new ProductAttribute(
                ProductAttributeId.newId(),
                name,
                value
        );
    }
}
