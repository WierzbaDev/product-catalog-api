package com.wierzbadev.demo.product.infrastructure.persistence.repository;

import com.wierzbadev.demo.product.infrastructure.entity.ProductEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface SpringProductRepository extends JpaRepository<ProductEntity, UUID> {
}
