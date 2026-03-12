package com.wierzbadev.demo.product.infrastructure.rest;

import com.wierzbadev.demo.product.application.dto.ProducerDto;
import com.wierzbadev.demo.product.application.producer.CreateProducerCommand;
import com.wierzbadev.demo.product.application.producer.CreateProducerUseCase;
import com.wierzbadev.demo.product.infrastructure.rest.requests.CreateProducerRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/producer")
public class CreateProducerController {

    private final CreateProducerUseCase useCase;

    @PostMapping("/create")
    public ResponseEntity<ProducerDto> createProducer(@RequestBody @Valid CreateProducerRequest request) {
        CreateProducerCommand cmd = new CreateProducerCommand(
                request.name(),
                request.country()
        );

        return ResponseEntity.ok(useCase.execute(cmd));
    }
}
