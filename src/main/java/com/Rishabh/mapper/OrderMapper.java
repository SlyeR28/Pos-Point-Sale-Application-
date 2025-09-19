package com.Rishabh.mapper;

import com.Rishabh.Entity.Order;
import com.Rishabh.Payloads.dto.OrderDto;

import java.util.stream.Collectors;

public class OrderMapper {

    public static OrderDto toDto(Order order){
        return OrderDto.builder()
                .id(order.getId())
                .totalAmount(order.getTotalAmount())
                .branchId(order.getBranch().getId())
                .cashier(UserMapper.toDto(order.getCashier()))
                .customer(order.getCustomer())
                .paymentType(order.getPaymentType())
                .createdAt(order.getCreatedAt())
                .items(order.getItemList().stream().
                        map(OrderItemMapper::toDto)
                        .collect(Collectors.toList()))
                .build();
    }
}
