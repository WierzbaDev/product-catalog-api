package com.wierzbadev.demo.product.application.producer;

import com.wierzbadev.demo.product.application.UseCase;
import com.wierzbadev.demo.product.application.dto.ProducerDto;
import com.wierzbadev.demo.product.domain.Producer;
import com.wierzbadev.demo.product.domain.ProducerRepository;
import com.wierzbadev.demo.product.domain.valueobject.CountryName;
import com.wierzbadev.demo.product.domain.valueobject.ProducerId;
import com.wierzbadev.demo.product.domain.valueobject.ProducerName;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@UseCase
@RequiredArgsConstructor
@Slf4j
public class UpdateProducerUseCase {

    private final ProducerRepository repository;

    @Transactional
    public ProducerDto execute(UUID id, UpdateProducerCommand cmd) {

        Producer producer = repository.findById(ProducerId.from(id))
                .orElseThrow(() -> new IllegalArgumentException("Producer with id " + id + " not found"));

        ProducerName name = cmd.name() != null
                ? new ProducerName(cmd.name())
                : null;

        CountryName country = cmd.country() != null
                ? new CountryName(cmd.country())
                : null;

        producer.update(name, country);

        var result = repository.save(producer);

        return new ProducerDto(
                result.getId().id(),
                result.getName().value(),
                result.getCountryName().name()
        );
    }
}
