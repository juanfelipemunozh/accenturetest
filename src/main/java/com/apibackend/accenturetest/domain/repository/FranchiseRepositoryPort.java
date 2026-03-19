package com.apibackend.accenturetest.domain.repository;

import com.apibackend.accenturetest.domain.model.Franchise;
import java.util.Optional;
import java.util.List;

public interface FranchiseRepositoryPort {
    Franchise save(Franchise franchise);
    Optional<Franchise> findById(Long id);
    Optional<Franchise> findByName(String name);
    List<Franchise> findAll();
}
