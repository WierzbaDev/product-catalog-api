package com.wierzbadev.demo.product.infrastructure.mapper;

import com.wierzbadev.demo.product.domain.ProductAttribute;
import com.wierzbadev.demo.product.domain.valueobject.AttributeName;
import com.wierzbadev.demo.product.domain.valueobject.AttributeValue;
import com.wierzbadev.demo.product.infrastructure.entity.ProductAttributeEntity;
import com.wierzbadev.demo.product.infrastructure.entity.ProductEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ProductAttributeMapper {

    private final ProducerMapper producerMapper;

    public ProductAttribute toDomain(ProductAttributeEntity e) {
        return ProductAttribute.create(
                new AttributeName(e.getName()),
                new AttributeValue(e.getValue())
        );
    }

    public ProductAttributeEntity toEntity(ProductAttribute d, ProductEntity parent) {
        ProductAttributeEntity entity = new ProductAttributeEntity();

        entity.setId(d.getId().value());
        entity.setName(d.getName().name());
        entity.setValue(d.getValue().value());
        entity.setProduct(parent);

        return entity;
    }
}
