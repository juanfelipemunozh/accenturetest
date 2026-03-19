package com.apibackend.accenturetest.infrastructure.persistence.repository;

import com.apibackend.accenturetest.infrastructure.persistence.entity.ProductEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface ProductJpaRepository extends JpaRepository<ProductEntity, Long> {
    List<ProductEntity> findByBranchId(Long branchId);
    Optional<ProductEntity> findByNameAndBranchId(String name, Long branchId);
}
