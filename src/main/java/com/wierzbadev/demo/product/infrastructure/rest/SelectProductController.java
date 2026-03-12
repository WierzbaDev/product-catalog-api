package com.wierzbadev.demo.product.infrastructure.rest;

import com.wierzbadev.demo.product.application.dto.ProductDto;
import com.wierzbadev.demo.product.application.product.GetProductsQuery;
import com.wierzbadev.demo.product.application.product.PageResponse;
import com.wierzbadev.demo.product.application.product.SelectProductUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/products")
public class SelectProductController {

    private final SelectProductUseCase useCase;

    @GetMapping
    public ResponseEntity<PageResponse<ProductDto>> findAll(@RequestParam(defaultValue = "0") Integer page, @RequestParam(defaultValue = "20") Integer size) {
        GetProductsQuery query = new GetProductsQuery(page, size);
        return ResponseEntity.ok(useCase.execute(query));
    }
}
