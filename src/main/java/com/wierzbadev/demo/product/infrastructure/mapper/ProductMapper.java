package com.wierzbadev.demo.product.infrastructure.mapper;

import com.wierzbadev.demo.product.application.dto.ProductDto;
import com.wierzbadev.demo.product.domain.Producer;
import com.wierzbadev.demo.product.domain.Product;
import com.wierzbadev.demo.product.domain.ProductAttribute;
import com.wierzbadev.demo.product.domain.valueobject.ProductId;
import com.wierzbadev.demo.product.domain.valueobject.ProductName;
import com.wierzbadev.demo.product.infrastructure.entity.ProducerEntity;
import com.wierzbadev.demo.product.infrastructure.entity.ProductAttributeEntity;
import com.wierzbadev.demo.product.infrastructure.entity.ProductEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class ProductMapper {

    private final ProducerMapper producerMapper;
    private final ProductAttributeMapper attributeMapper;

    public Product toDomain(ProductEntity e) {
        Producer producer = producerMapper.toDomain(e.getProducer());

        List<ProductAttribute> attributes = e.getAttributes().stream()
                .map(attributeMapper::toDomain)
                .toList();

        return Product.restore(
                ProductId.from(e.getId()),
                new ProductName(e.getName()),
                producer,
                attributes
        );
    }

    public ProductEntity toEntity(Product d) {
        ProductEntity entity = new ProductEntity();

        entity.setId(d.getId().value());
        entity.setName(d.getName().value());

        ProducerEntity producerEntity = producerMapper.toEntity(d.getProducer());
        entity.setProducer(producerEntity);

        List<ProductAttributeEntity> entities = d.getAttributes().stream()
                .map(pae -> attributeMapper.toEntity(pae, entity))
                .toList();

        entity.setAttributes(entities);

        return entity;
    }

    public ProductDto toDto(Product product) {

        Map<String, String> attributes =
                product.getAttributes()
                        .stream()
                        .collect(Collectors.toMap(
                                a -> a.getName().name(),
                                a -> a.getValue().value()
                        ));

        return new ProductDto(
                product.getId().value(),
                product.getName().value(),
                product.getProducer().getName().value(),
                attributes
        );
    }
}
