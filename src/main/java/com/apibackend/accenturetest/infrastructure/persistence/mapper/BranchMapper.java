package com.apibackend.accenturetest.infrastructure.persistence.mapper;

import com.apibackend.accenturetest.domain.model.Branch;
import com.apibackend.accenturetest.infrastructure.persistence.entity.BranchEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class BranchMapper {

    private final ProductMapper productMapper;

    public Branch toDomain(BranchEntity entity) {
        if (entity == null) return null;
        return Branch.builder()
                .id(entity.getId())
                .name(entity.getName())
                .franchiseId(entity.getFranchise() != null ? entity.getFranchise().getId() : null)
                .products(entity.getProducts() == null ? null :
                        entity.getProducts().stream()
                                .map(productMapper::toDomain)
                                .collect(Collectors.toList()))
                .build();
    }

    public BranchEntity toEntity(Branch domain) {
        if (domain == null) return null;
        return BranchEntity.builder()
                .id(domain.getId())
                .name(domain.getName())
                .build();
    }
}
