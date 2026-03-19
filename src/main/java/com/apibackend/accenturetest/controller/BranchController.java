package com.apibackend.accenturetest.controller;

import com.apibackend.accenturetest.application.service.BranchService;
import com.apibackend.accenturetest.dto.BranchDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class BranchController {

    private final BranchService branchService;

    // Endpoint para agregar una nueva sucursal a la franquicia
    @PostMapping("/franchises/{franchiseId}/branches")
    public ResponseEntity<BranchDTO> addBranch(@PathVariable Long franchiseId, @RequestBody BranchDTO request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(branchService.addBranch(franchiseId, request));
    }

    // Endpoint que permita actualizar el nombre de la sucursal
    @PatchMapping("/branches/{id}/name")
    public ResponseEntity<BranchDTO> updateBranchName(@PathVariable Long id, @RequestBody BranchDTO request) {
        return ResponseEntity.ok(branchService.updateBranchName(id, request.getName()));
    }
}
