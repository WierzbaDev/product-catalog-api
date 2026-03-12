package com.wierzbadev.demo.product.domain;

import com.wierzbadev.demo.product.domain.valueobject.ProducerId;

import java.util.Optional;

public interface ProducerRepository {
    Optional<Producer> findById(ProducerId id);
    ProducerId save(Producer producer);
}
