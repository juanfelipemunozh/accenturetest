package com.apibackend.accenturetest.infrastructure.persistence.adapter;

import com.apibackend.accenturetest.domain.model.Branch;
import com.apibackend.accenturetest.domain.repository.BranchRepositoryPort;
import com.apibackend.accenturetest.infrastructure.persistence.entity.BranchEntity;
import com.apibackend.accenturetest.infrastructure.persistence.entity.FranchiseEntity;
import com.apibackend.accenturetest.infrastructure.persistence.mapper.BranchMapper;
import com.apibackend.accenturetest.infrastructure.persistence.repository.BranchJpaRepository;
import com.apibackend.accenturetest.infrastructure.persistence.repository.FranchiseJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class BranchPersistenceAdapter implements BranchRepositoryPort {

    private final BranchJpaRepository branchJpaRepository;
    private final FranchiseJpaRepository franchiseJpaRepository;
    private final BranchMapper branchMapper;

    @Override
    public Branch save(Branch branch) {
        BranchEntity entity = branchMapper.toEntity(branch);
        
        if (branch.getFranchiseId() != null) {
            FranchiseEntity franchiseEntity = franchiseJpaRepository.findById(branch.getFranchiseId())
                    .orElseThrow(() -> new IllegalArgumentException("Franquicia no encontrada"));
            entity.setFranchise(franchiseEntity);
        } else if (branch.getId() != null) {
            // If updating, preserve existing franchise if not provided
            branchJpaRepository.findById(branch.getId())
                    .ifPresent(existing -> entity.setFranchise(existing.getFranchise()));
        }

        BranchEntity saved = branchJpaRepository.save(entity);
        return branchMapper.toDomain(saved);
    }

    @Override
    public Optional<Branch> findById(Long id) {
        return branchJpaRepository.findById(id)
                .map(branchMapper::toDomain);
    }

    @Override
    public Optional<Branch> findByNameAndFranchiseId(String name, Long franchiseId) {
        return branchJpaRepository.findByNameAndFranchiseId(name, franchiseId)
                .map(branchMapper::toDomain);
    }
}
