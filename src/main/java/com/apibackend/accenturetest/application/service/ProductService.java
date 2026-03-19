package com.apibackend.accenturetest.application.service;

import com.apibackend.accenturetest.domain.model.Branch;
import com.apibackend.accenturetest.domain.model.Product;
import com.apibackend.accenturetest.domain.repository.BranchRepositoryPort;
import com.apibackend.accenturetest.domain.repository.ProductRepositoryPort;
import com.apibackend.accenturetest.dto.ProductDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepositoryPort productRepositoryPort;
    private final BranchRepositoryPort branchRepositoryPort;

    @Transactional
    public ProductDTO addProduct(Long branchId, ProductDTO request) {
        Branch branch = branchRepositoryPort.findById(branchId)
                .orElseThrow(() -> new IllegalArgumentException("Sucursal no encontrada"));

        if (productRepositoryPort.findByNameAndBranchId(request.getName(), branchId).isPresent()) {
            throw new IllegalArgumentException("Esta sucursal ya tiene un producto con ese nombre");
        }

        Product product = Product.builder()
                .name(request.getName())
                .stock(request.getStock())
                .branchId(branchId)
                .build();

        Product saved = productRepositoryPort.save(product);
        return mapToDTO(saved, branch.getName());
    }

    @Transactional
    public void deleteProduct(Long branchId, Long productId) {
        Product product = productRepositoryPort.findById(productId)
                .orElseThrow(() -> new IllegalArgumentException("Producto no encontrado"));

        if (!product.getBranchId().equals(branchId)) {
            throw new IllegalArgumentException("El producto no pertenece a la sucursal indicada");
        }

        productRepositoryPort.deleteById(productId);
    }

    @Transactional
    public ProductDTO updateStock(Long productId, Integer newStock) {
        Product product = productRepositoryPort.findById(productId)
                .orElseThrow(() -> new IllegalArgumentException("Producto no encontrado"));

        product.setStock(newStock);
        return mapToDTO(productRepositoryPort.save(product), null);
    }

    @Transactional
    public ProductDTO updateProductName(Long productId, String newName) {
        Product product = productRepositoryPort.findById(productId)
                .orElseThrow(() -> new IllegalArgumentException("Producto no encontrado"));
        product.setName(newName);
        return mapToDTO(productRepositoryPort.save(product), null);
    }

    private ProductDTO mapToDTO(Product product, String branchName) {
        return ProductDTO.builder()
                .id(product.getId())
                .name(product.getName())
                .stock(product.getStock())
                .branchName(branchName != null ? branchName : (product.getBranchId() != null ? "Branch " + product.getBranchId() : null))
                .build();
    }
}
