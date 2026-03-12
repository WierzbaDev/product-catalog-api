package com.wierzbadev.demo.product.infrastructure.persistence.jpa;

import com.wierzbadev.demo.product.domain.Product;
import com.wierzbadev.demo.product.domain.ProductRepository;
import com.wierzbadev.demo.product.infrastructure.mapper.ProductMapper;
import com.wierzbadev.demo.product.infrastructure.persistence.repository.SpringProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class JpaProductRepository implements ProductRepository {

    private final SpringProductRepository repository;
    private final ProductMapper mapper;

    @Override
    public Product save(Product product) {
        var result = repository.save(mapper.toEntity(product));
        return mapper.toDomain(result);
    }
}
