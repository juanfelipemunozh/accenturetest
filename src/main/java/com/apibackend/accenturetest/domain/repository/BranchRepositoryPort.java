package com.apibackend.accenturetest.domain.repository;

import com.apibackend.accenturetest.domain.model.Branch;
import java.util.Optional;

public interface BranchRepositoryPort {
    Branch save(Branch branch);
    Optional<Branch> findById(Long id);
    Optional<Branch> findByNameAndFranchiseId(String name, Long franchiseId);
}
