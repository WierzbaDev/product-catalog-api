package com.wierzbadev.demo.product.infrastructure.persistence.jpa;

import com.wierzbadev.demo.product.domain.Producer;
import com.wierzbadev.demo.product.domain.ProducerRepository;
import com.wierzbadev.demo.product.domain.Product;
import com.wierzbadev.demo.product.domain.valueobject.ProducerId;
import com.wierzbadev.demo.product.infrastructure.mapper.ProducerMapper;
import com.wierzbadev.demo.product.infrastructure.persistence.repository.SpringProducerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class JpaProducerRepository implements ProducerRepository {

    private final SpringProducerRepository repository;
    private final ProducerMapper mapper;

    @Override
    public Optional<Producer> findById(ProducerId id) {
        return repository.findById(id.id())
                .map(mapper::toDomain);
    }

    @Override
    public ProducerId save(Producer producer) {
        var result = repository.save(mapper.toEntity(producer));
        return ProducerId.from(result.getId());
    }
}
