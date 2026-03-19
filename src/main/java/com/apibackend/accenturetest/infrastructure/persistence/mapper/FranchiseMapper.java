package com.apibackend.accenturetest.infrastructure.persistence.mapper;

import com.apibackend.accenturetest.domain.model.Franchise;
import com.apibackend.accenturetest.infrastructure.persistence.entity.FranchiseEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class FranchiseMapper {

    private final BranchMapper branchMapper;

    public Franchise toDomain(FranchiseEntity entity) {
        if (entity == null) return null;
        return Franchise.builder()
                .id(entity.getId())
                .name(entity.getName())
                .branches(entity.getBranches() == null ? null :
                        entity.getBranches().stream()
                                .map(branchMapper::toDomain)
                                .collect(Collectors.toList()))
                .build();
    }

    public FranchiseEntity toEntity(Franchise domain) {
        if (domain == null) return null;
        return FranchiseEntity.builder()
                .id(domain.getId())
                .name(domain.getName())
                .build();
    }
}
