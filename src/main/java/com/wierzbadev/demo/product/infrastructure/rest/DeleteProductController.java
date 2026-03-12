package com.wierzbadev.demo.product.infrastructure.rest;

import com.wierzbadev.demo.product.application.product.DeleteProductUseCase;
import com.wierzbadev.demo.product.domain.valueobject.ProductId;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/product")
public class DeleteProductController {

    private final DeleteProductUseCase useCase;

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        useCase.execute(new ProductId(id));

        return ResponseEntity.noContent().build();
    }
}
