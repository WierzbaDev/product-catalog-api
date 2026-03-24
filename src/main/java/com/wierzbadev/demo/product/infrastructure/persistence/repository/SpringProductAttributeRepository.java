package com.wierzbadev.demo.product.infrastructure.persistence.repository;

import com.wierzbadev.demo.product.infrastructure.entity.ProductAttributeEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface SpringProductAttributeRepository extends JpaRepository<ProductAttributeEntity, UUID> {
}
