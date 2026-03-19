package com.apibackend.accenturetest.application.service;

import com.apibackend.accenturetest.domain.model.Franchise;
import com.apibackend.accenturetest.domain.repository.FranchiseRepositoryPort;
import com.apibackend.accenturetest.dto.FranchiseDTO;
import com.apibackend.accenturetest.dto.ProductDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class FranchiseService {

    private final FranchiseRepositoryPort franchiseRepositoryPort;

    @Transactional
    public FranchiseDTO addFranchise(FranchiseDTO request) {
        if (franchiseRepositoryPort.findByName(request.getName()).isPresent()) {
            throw new IllegalArgumentException("Ya existe una franquicia con ese nombre");
        }
        Franchise franchise = Franchise.builder()
                .name(request.getName())
                .build();

        Franchise saved = franchiseRepositoryPort.save(franchise);
        return mapToDTO(saved);
    }

    @Transactional
    public FranchiseDTO updateFranchiseName(Long id, String newName) {
        Franchise franchise = franchiseRepositoryPort.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Franquicia no encontrada"));
        franchise.setName(newName);
        return mapToDTO(franchiseRepositoryPort.save(franchise));
    }

    // Obtener el producto con mayor stock por cada sucursal de una franquicia
    @Transactional(readOnly = true)
    public List<ProductDTO> getTopStockProductsByFranchise(Long franchiseId) {
        Franchise franchise = franchiseRepositoryPort.findById(franchiseId)
                .orElseThrow(() -> new IllegalArgumentException("Franquicia no encontrada"));

        return franchise.getBranches().stream()
                .flatMap(branch -> branch.getProducts().stream()
                        .map(product -> ProductDTO.builder()
                                .id(product.getId())
                                .name(product.getName())
                                .stock(product.getStock())
                                .branchName(branch.getName())
                                .build()))
                .collect(Collectors.groupingBy(ProductDTO::getBranchName))
                .values().stream()
                .map(products -> products.stream()
                        .max(Comparator.comparing(ProductDTO::getStock))
                        .orElse(null))
                .filter(p -> p != null)
                .collect(Collectors.toList());
    }

    private FranchiseDTO mapToDTO(Franchise franchise) {
        return FranchiseDTO.builder()
                .id(franchise.getId())
                .name(franchise.getName())
                .build();
    }
}
