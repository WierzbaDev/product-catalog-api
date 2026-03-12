package com.wierzbadev.demo.product.domain;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.UUID;


public interface ProductRepository {
    Product save(Product product);
    Page<Product> findAll(Pageable pageable);
    Page<Product> search(
            UUID producerId,
            String productName,
            String producerCountry,
            Pageable pageable
    );

}
