package com.apibackend.accenturetest.domain.repository;

import com.apibackend.accenturetest.domain.model.Product;
import java.util.Optional;

public interface ProductRepositoryPort {
    Product save(Product product);
    Optional<Product> findById(Long id);
    Optional<Product> findByNameAndBranchId(String name, Long branchId);
    void deleteById(Long id);
}
