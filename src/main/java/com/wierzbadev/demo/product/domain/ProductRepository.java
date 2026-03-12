package com.wierzbadev.demo.product.domain;

import com.wierzbadev.demo.product.domain.valueobject.ProductId;

import java.util.Optional;

public interface ProductRepository {
    Product save(Product product);
    void delete(Product product);
    Optional<Product> findById(ProductId productId);
}
