package com.wierzbadev.demo.product.application.product;

import com.wierzbadev.demo.product.application.UseCase;
import com.wierzbadev.demo.product.domain.Product;
import com.wierzbadev.demo.product.domain.ProductRepository;
import com.wierzbadev.demo.product.domain.valueobject.ProductId;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.transaction.annotation.Transactional;

@UseCase
@RequiredArgsConstructor
@Slf4j
public class DeleteProductUseCase {

    private final ProductRepository repository;

    @Transactional
    public void execute(ProductId productId) {

        Product product = repository.findById(productId)
                .orElseThrow(() -> new IllegalArgumentException("Product: " + productId.value() + " not found"));

        repository.delete(product);
    }
}
