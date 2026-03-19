package com.apibackend.accenturetest.application.service;

import com.apibackend.accenturetest.domain.model.Branch;
import com.apibackend.accenturetest.domain.model.Franchise;
import com.apibackend.accenturetest.domain.repository.BranchRepositoryPort;
import com.apibackend.accenturetest.domain.repository.FranchiseRepositoryPort;
import com.apibackend.accenturetest.dto.BranchDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class BranchService {

    private final BranchRepositoryPort branchRepositoryPort;
    private final FranchiseRepositoryPort franchiseRepositoryPort;

    @Transactional
    public BranchDTO addBranch(Long franchiseId, BranchDTO request) {
        Franchise franchise = franchiseRepositoryPort.findById(franchiseId)
                .orElseThrow(() -> new IllegalArgumentException("Franquicia no encontrada"));

        if (branchRepositoryPort.findByNameAndFranchiseId(request.getName(), franchiseId).isPresent()) {
            throw new IllegalArgumentException("Esta franquicia ya tiene una sucursal con ese nombre");
        }

        Branch branch = Branch.builder()
                .name(request.getName())
                .franchiseId(franchiseId)
                .build();
        
        Branch saved = branchRepositoryPort.save(branch);
        return mapToDTO(saved, franchise.getName());
    }

    @Transactional
    public BranchDTO updateBranchName(Long id, String newName) {
        Branch branch = branchRepositoryPort.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Sucursal no encontrada"));
        branch.setName(newName);
        return mapToDTO(branchRepositoryPort.save(branch), null);
    }

    private BranchDTO mapToDTO(Branch branch, String franchiseName) {
        return BranchDTO.builder()
                .id(branch.getId())
                .name(branch.getName())
                .franchiseName(franchiseName != null ? franchiseName : (branch.getFranchiseId() != null ? "Franchise " + branch.getFranchiseId() : null))
                .build();
    }
}
