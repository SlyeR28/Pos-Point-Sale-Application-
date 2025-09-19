package com.Rishabh.Payloads.dto;

import com.Rishabh.Entity.Branch;
import com.Rishabh.Entity.Product;
import jakarta.persistence.Column;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class InventoryDto {


    private Long id;
    private BranchDto branch;
    private Long branchId;
    private Long productId;
    private ProductDto product;
    private Integer quantity;
    private LocalDateTime lastUpdated;
}
