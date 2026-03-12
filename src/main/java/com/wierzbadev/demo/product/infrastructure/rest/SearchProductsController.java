package com.wierzbadev.demo.product.infrastructure.rest;

import com.wierzbadev.demo.product.application.dto.ProductDto;
import com.wierzbadev.demo.product.application.product.PageResponse;
import com.wierzbadev.demo.product.application.product.SearchProductsQuery;
import com.wierzbadev.demo.product.application.product.SearchProductsUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/products")
public class SearchProductsController {

    private final SearchProductsUseCase useCase;

    @GetMapping("/search")
    public ResponseEntity<PageResponse<ProductDto>> search(
            @RequestParam(required = false) UUID producerId,
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String country,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size
    ) {
        SearchProductsQuery query = new SearchProductsQuery(
                producerId,
                name,
                country,
                page,
                size
        );

        return ResponseEntity.ok(useCase.execute(query));
    }

}
