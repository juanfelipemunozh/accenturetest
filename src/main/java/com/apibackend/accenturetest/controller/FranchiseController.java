package com.apibackend.accenturetest.controller;

import com.apibackend.accenturetest.application.service.FranchiseService;
import com.apibackend.accenturetest.dto.FranchiseDTO;
import com.apibackend.accenturetest.dto.ProductDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class FranchiseController {

    private final FranchiseService franchiseService;

    // Endpoint para agregar una nueva franquicia
    @PostMapping("/franchises")
    public ResponseEntity<FranchiseDTO> addFranchise(@RequestBody FranchiseDTO request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(franchiseService.addFranchise(request));
    }

    // Endpoint que permita actualizar el nombre de la franquicia
    @PatchMapping("/franchises/{id}/name")
    public ResponseEntity<FranchiseDTO> updateFranchiseName(@PathVariable Long id, @RequestBody FranchiseDTO request) {
        return ResponseEntity.ok(franchiseService.updateFranchiseName(id, request.getName()));
    }

    // Endpoint para mostrar producto con más stock por sucursal
    @GetMapping("/franchises/{id}/top-products")
    public ResponseEntity<List<ProductDTO>> getTopStockProducts(@PathVariable Long id) {
        return ResponseEntity.ok(franchiseService.getTopStockProductsByFranchise(id));
    }
}
