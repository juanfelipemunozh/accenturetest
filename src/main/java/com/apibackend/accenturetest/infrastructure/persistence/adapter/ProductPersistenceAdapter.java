package com.apibackend.accenturetest.infrastructure.persistence.adapter;

import com.apibackend.accenturetest.domain.model.Product;
import com.apibackend.accenturetest.domain.repository.ProductRepositoryPort;
import com.apibackend.accenturetest.infrastructure.persistence.entity.BranchEntity;
import com.apibackend.accenturetest.infrastructure.persistence.entity.ProductEntity;
import com.apibackend.accenturetest.infrastructure.persistence.mapper.ProductMapper;
import com.apibackend.accenturetest.infrastructure.persistence.repository.BranchJpaRepository;
import com.apibackend.accenturetest.infrastructure.persistence.repository.ProductJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class ProductPersistenceAdapter implements ProductRepositoryPort {

    private final ProductJpaRepository productJpaRepository;
    private final BranchJpaRepository branchJpaRepository;
    private final ProductMapper productMapper;

    @Override
    public Product save(Product product) {
        ProductEntity entity = productMapper.toEntity(product);
        
        if (product.getBranchId() != null) {
            BranchEntity branchEntity = branchJpaRepository.findById(product.getBranchId())
                    .orElseThrow(() -> new IllegalArgumentException("Sucursal no encontrada"));
            entity.setBranch(branchEntity);
        } else if (product.getId() != null) {
            // If updating, preserve existing branch if not provided
            productJpaRepository.findById(product.getId())
                    .ifPresent(existing -> entity.setBranch(existing.getBranch()));
        }
        
        ProductEntity saved = productJpaRepository.save(entity);
        return productMapper.toDomain(saved);
    }

    @Override
    public Optional<Product> findById(Long id) {
        return productJpaRepository.findById(id)
                .map(productMapper::toDomain);
    }

    @Override
    public Optional<Product> findByNameAndBranchId(String name, Long branchId) {
        return productJpaRepository.findByNameAndBranchId(name, branchId)
                .map(productMapper::toDomain);
    }

    @Override
    public void deleteById(Long id) {
        productJpaRepository.deleteById(id);
    }
}
