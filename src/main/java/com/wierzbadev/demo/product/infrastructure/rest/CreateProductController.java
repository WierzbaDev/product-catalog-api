package com.wierzbadev.demo.product.infrastructure.rest;

import com.wierzbadev.demo.product.application.dto.ProductDto;
import com.wierzbadev.demo.product.application.product.CreateProductCommand;
import com.wierzbadev.demo.product.application.product.CreateProductUseCase;
import com.wierzbadev.demo.product.infrastructure.rest.requests.CreateProductRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/product")
public class CreateProductController {

    private final CreateProductUseCase useCase;

    @PostMapping("/create")
    public ResponseEntity<ProductDto> createProduct(@RequestBody @Valid CreateProductRequest request) {

        CreateProductCommand cmd = new CreateProductCommand(
                request.name(),
                request.producerId(),
                request.attributes()
        );

        return ResponseEntity.ok(useCase.execute(cmd));
    }
}
