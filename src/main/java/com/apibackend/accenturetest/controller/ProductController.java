package com.apibackend.accenturetest.controller;

import com.apibackend.accenturetest.application.service.ProductService;
import com.apibackend.accenturetest.dto.ProductDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    // Endpoint para agregar un nuevo producto a la sucursal
    @PostMapping("/branches/{branchId}/products")
    public ResponseEntity<ProductDTO> addProduct(@PathVariable Long branchId, @RequestBody ProductDTO request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(productService.addProduct(branchId, request));
    }

    // Endpoint para eliminar un producto de una sucursal
    @DeleteMapping("/branches/{branchId}/products/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long branchId, @PathVariable Long id) {
        productService.deleteProduct(branchId, id);
        return ResponseEntity.noContent().build();
    }

    // Endpoint para modificar el Stock de un producto
    @PatchMapping("/products/{id}/stock")
    public ResponseEntity<ProductDTO> updateStock(@PathVariable Long id, @RequestBody ProductDTO request) {
        return ResponseEntity.ok(productService.updateStock(id, request.getStock()));
    }

    // Endpoint que permita actualizar el nombre del producto
    @PatchMapping("/products/{id}/name")
    public ResponseEntity<ProductDTO> updateProductName(@PathVariable Long id, @RequestBody ProductDTO request) {
        return ResponseEntity.ok(productService.updateProductName(id, request.getName()));
    }
}
