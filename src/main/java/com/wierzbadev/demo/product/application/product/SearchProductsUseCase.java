package com.wierzbadev.demo.product.application.product;

import com.wierzbadev.demo.product.application.UseCase;
import com.wierzbadev.demo.product.application.dto.ProductDto;
import com.wierzbadev.demo.product.domain.Product;
import com.wierzbadev.demo.product.domain.ProductRepository;
import com.wierzbadev.demo.product.infrastructure.mapper.ProductMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;

import java.util.List;

@UseCase
@RequiredArgsConstructor
@Slf4j
public class SearchProductsUseCase {

    private final ProductRepository repository;
    private final ProductMapper mapper;

    public PageResponse<ProductDto> execute(SearchProductsQuery query) {
        PageRequest pageable = PageRequest.of(query.page(), query.size());

        Page<Product> products = repository.search(
                query.producerID(),
                query.productName(),
                query.producerCountry(),
                pageable
        );

        List<ProductDto> content = products.getContent().stream()
                .map(mapper::toDto)
                .toList();

        return new PageResponse<>(
                content,
                products.getNumber(),
                products.getSize(),
                products.getTotalElements(),
                products.getTotalPages()
        );
    }
}
