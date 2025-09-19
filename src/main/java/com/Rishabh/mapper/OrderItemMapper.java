package com.Rishabh.mapper;

import com.Rishabh.Entity.OrderItem;
import com.Rishabh.Payloads.dto.OrderItemDto;

public class OrderItemMapper {

    public static OrderItemDto toDto(OrderItem item){
        if(item == null)return null;

        return OrderItemDto.builder()
                .id(item.getId())
                .productId(item.getProduct().getId())
                .quantity(item.getQuantity())
                .price(item.getPrice())
                .productDto(ProductMapper.toDto(item.getProduct()))
                .build();
    }
}
