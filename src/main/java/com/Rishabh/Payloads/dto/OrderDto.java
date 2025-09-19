package com.Rishabh.Payloads.dto;

import com.Rishabh.Entity.Customer;
import com.Rishabh.Entity.OrderItem;
import com.Rishabh.domain.PaymentType;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
public class OrderDto {

    private Long id;
    private Double totalAmount;
    private LocalDateTime createdAt;
    private Long branchId;
    private Long customerId;
    private BranchDto branch;

    private UserDto cashier;

    private Customer customer;

    private List<OrderItemDto>items;

    private PaymentType paymentType;
}
