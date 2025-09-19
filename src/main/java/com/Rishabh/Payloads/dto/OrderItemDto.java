package com.Rishabh.Payloads.dto;

import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class OrderItemDto {

    private Long id;
    private Integer quantity;
    private Double price;
    private ProductDto productDto;
    private Long productId;
    private Long orderId;
}
