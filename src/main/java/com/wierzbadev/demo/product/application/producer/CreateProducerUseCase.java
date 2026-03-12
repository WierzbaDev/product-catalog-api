package com.wierzbadev.demo.product.application.producer;

import com.wierzbadev.demo.product.application.UseCase;
import com.wierzbadev.demo.product.application.dto.ProducerDto;
import com.wierzbadev.demo.product.domain.Producer;
import com.wierzbadev.demo.product.domain.ProducerRepository;
import com.wierzbadev.demo.product.domain.valueobject.CountryName;
import com.wierzbadev.demo.product.domain.valueobject.ProducerName;
import lombok.RequiredArgsConstructor;
import org.springframework.transaction.annotation.Transactional;

@UseCase
@RequiredArgsConstructor
public class CreateProducerUseCase {

    private final ProducerRepository repository;

    @Transactional
    public ProducerDto execute(CreateProducerCommand cmd) {

        Producer producer = Producer.create(
                new ProducerName(cmd.name()),
                new CountryName(cmd.country())
        );


        var newProducer = repository.save(producer);
        return new ProducerDto(
                newProducer.getId().id(),
                newProducer.getName().value(),
                newProducer.getCountryName().name()
        );
    }
}
