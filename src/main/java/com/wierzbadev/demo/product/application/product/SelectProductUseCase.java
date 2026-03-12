package com.wierzbadev.demo.product.application.product;

import com.wierzbadev.demo.product.application.UseCase;
import com.wierzbadev.demo.product.application.dto.ProductDto;
import com.wierzbadev.demo.product.domain.Product;
import com.wierzbadev.demo.product.domain.ProductRepository;
import com.wierzbadev.demo.product.infrastructure.mapper.ProductMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;

import java.util.List;

@UseCase
@RequiredArgsConstructor
public class SelectProductUseCase {

    private final ProductRepository repository;
    private final ProductMapper productMapper;

    public PageResponse<ProductDto> execute(GetProductsQuery query) {

        Page<Product> products =
                repository.findAll(PageRequest.of(query.page(), query.size()));

        List<ProductDto> dtos =
                products.stream()
                        .map(productMapper::toDto)
                        .toList();

        return new PageResponse<>(
                dtos,
                products.getNumber(),
                products.getSize(),
                products.getTotalElements(),
                products.getTotalPages()
        );
    }
}
