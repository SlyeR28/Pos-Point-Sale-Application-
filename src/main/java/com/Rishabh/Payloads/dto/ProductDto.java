package com.Rishabh.Payloads.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@Builder
@NoArgsConstructor
public class ProductDto {

    private Long id;
    private String name;
    private String sku;
    private String description;
    private double mrp;
    private double sellingPrice;
    private String brand;
    private String image;
    private Long categoryId;
    private Long storeId;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
