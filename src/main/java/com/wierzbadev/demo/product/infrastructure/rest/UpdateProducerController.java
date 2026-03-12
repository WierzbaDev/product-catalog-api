package com.wierzbadev.demo.product.infrastructure.rest;

import com.wierzbadev.demo.product.application.dto.ProducerDto;
import com.wierzbadev.demo.product.application.producer.UpdateProducerCommand;
import com.wierzbadev.demo.product.application.producer.UpdateProducerUseCase;
import com.wierzbadev.demo.product.infrastructure.rest.requests.UpdateProducerRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/producer")
public class UpdateProducerController {

    private final UpdateProducerUseCase useCase;

    @PatchMapping("/update/{id}")
    public ResponseEntity<ProducerDto> update(@PathVariable UUID id, @RequestBody @Valid UpdateProducerRequest request) {

        UpdateProducerCommand command = new UpdateProducerCommand(
                request.name(),
                request.country()
        );

        return ResponseEntity.ok(useCase.execute(id, command));
    }
}
