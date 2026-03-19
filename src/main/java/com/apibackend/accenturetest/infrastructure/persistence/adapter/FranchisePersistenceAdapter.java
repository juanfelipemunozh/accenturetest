package com.apibackend.accenturetest.infrastructure.persistence.adapter;

import com.apibackend.accenturetest.domain.model.Franchise;
import com.apibackend.accenturetest.domain.repository.FranchiseRepositoryPort;
import com.apibackend.accenturetest.infrastructure.persistence.entity.FranchiseEntity;
import com.apibackend.accenturetest.infrastructure.persistence.mapper.FranchiseMapper;
import com.apibackend.accenturetest.infrastructure.persistence.repository.FranchiseJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class FranchisePersistenceAdapter implements FranchiseRepositoryPort {

    private final FranchiseJpaRepository franchiseJpaRepository;
    private final FranchiseMapper franchiseMapper;

    @Override
    public Franchise save(Franchise franchise) {
        FranchiseEntity entity = franchiseMapper.toEntity(franchise);
        FranchiseEntity saved = franchiseJpaRepository.save(entity);
        return franchiseMapper.toDomain(saved);
    }

    @Override
    public Optional<Franchise> findById(Long id) {
        return franchiseJpaRepository.findById(id)
                .map(franchiseMapper::toDomain);
    }

    @Override
    public Optional<Franchise> findByName(String name) {
        return franchiseJpaRepository.findByName(name)
                .map(franchiseMapper::toDomain);
    }

    @Override
    public List<Franchise> findAll() {
        return franchiseJpaRepository.findAll().stream()
                .map(franchiseMapper::toDomain)
                .collect(Collectors.toList());
    }
}
