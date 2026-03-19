package com.apibackend.accenturetest.infrastructure.persistence.repository;

import com.apibackend.accenturetest.infrastructure.persistence.entity.BranchEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface BranchJpaRepository extends JpaRepository<BranchEntity, Long> {
    List<BranchEntity> findByFranchiseId(Long franchiseId);
    Optional<BranchEntity> findByNameAndFranchiseId(String name, Long franchiseId);
}
