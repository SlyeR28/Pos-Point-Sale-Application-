package com.Rishabh.mapper;

import com.Rishabh.Entity.Branch;
import com.Rishabh.Entity.Store;
import com.Rishabh.Payloads.dto.BranchDto;

import java.time.LocalDateTime;
import java.util.stream.Collectors;

public class BranchMapper {
    public static BranchDto toDto(Branch branch) {
        if (branch == null) return null;

        return BranchDto.builder()
                .id(branch.getId())
                .name(branch.getName())
                .address(branch.getAddress())
                .phone(branch.getPhone())
                .email(branch.getEmail())
                .workingDays(branch.getWorkingDays() != null
                        ? branch.getWorkingDays().stream().collect(Collectors.toList())
                        : null)
                .openTime(branch.getOpenTime())
                .closeTime(branch.getCloseTime())
                .createdAt(branch.getCreatedAt())
                .updatedAt(branch.getUpdatedAt())
                .storeId(branch.getStore() != null ? branch.getStore().getId() : null)
                .build();
    }

    // Convert DTO → Entity
    public static Branch toEntity(BranchDto dto , Store store) {
        if (dto == null) return null;

        Branch branch = new Branch();
        branch.setId(dto.getId());
        branch.setName(dto.getName());
        branch.setAddress(dto.getAddress());
        branch.setPhone(dto.getPhone());
        branch.setEmail(dto.getEmail());
        branch.setWorkingDays(dto.getWorkingDays() != null
                ? dto.getWorkingDays().stream().collect(Collectors.toList())
                : null);
        branch.setOpenTime(dto.getOpenTime());
        branch.setCloseTime(dto.getCloseTime());
        branch.setCreatedAt(LocalDateTime.now());
        branch.setUpdatedAt(LocalDateTime.now());


        return branch;

    }

}
