package com.apibackend.accenturetest.infrastructure.persistence.repository;

import com.apibackend.accenturetest.infrastructure.persistence.entity.FranchiseEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface FranchiseJpaRepository extends JpaRepository<FranchiseEntity, Long> {
    Optional<FranchiseEntity> findByName(String name);
}
