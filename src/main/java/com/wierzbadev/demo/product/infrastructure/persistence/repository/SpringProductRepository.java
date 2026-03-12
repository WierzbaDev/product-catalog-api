package com.wierzbadev.demo.product.infrastructure.persistence.repository;

import com.wierzbadev.demo.product.infrastructure.entity.ProductEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.UUID;

public interface SpringProductRepository extends JpaRepository<ProductEntity, UUID> {

    @EntityGraph(attributePaths = {"attributes", "producer"})
    Page<ProductEntity> findAll(Pageable pageable);

    @EntityGraph(attributePaths = {"producer", "attributes"})
    @Query("""
        SELECT p FROM ProductEntity p
        WHERE (:producerId IS NULL OR p.producer.id = :producerId)
        AND (:productName IS NULL OR LOWER(p.name) LIKE LOWER(CONCAT('%', :productName, '%')))
        AND (:producerCountry IS NULL OR LOWER(p.producer.country) = LOWER(:producerCountry))
""")
    Page<ProductEntity> search(
            UUID producerId,
            String productName,
            String producerCountry,
            Pageable pageable
    );
}
