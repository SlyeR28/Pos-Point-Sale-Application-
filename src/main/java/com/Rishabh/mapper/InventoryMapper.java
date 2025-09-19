package com.Rishabh.mapper;

import com.Rishabh.Entity.Branch;
import com.Rishabh.Entity.Inventory;
import com.Rishabh.Entity.Product;
import com.Rishabh.Payloads.dto.InventoryDto;

public class InventoryMapper {
    // Entity → DTO
    public static InventoryDto toDto(Inventory inventory) {
        if (inventory == null) {
            return null;
        }

        return InventoryDto.builder()
                .id(inventory.getId())
                .branchId(inventory.getBranch().getId())
                .productId(inventory.getProduct().getId())
                .product(ProductMapper.toDto(inventory.getProduct()))
                .quantity(inventory.getQuantity())
                .lastUpdated(inventory.getLastUpdated())
                .build();
    }

    // DTO → Entity
    public static Inventory toEntity(InventoryDto dto , Branch branch , Product product) {


        return Inventory.builder()
                .id(dto.getId())
                .branch(branch)
                .product(product)
                .quantity(dto.getQuantity())
                .build();
    }
}
