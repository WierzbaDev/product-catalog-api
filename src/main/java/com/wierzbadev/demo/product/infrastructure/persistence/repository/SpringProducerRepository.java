package com.wierzbadev.demo.product.infrastructure.persistence.repository;

import com.wierzbadev.demo.product.infrastructure.entity.ProducerEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface SpringProducerRepository extends JpaRepository<ProducerEntity, UUID> {
}
