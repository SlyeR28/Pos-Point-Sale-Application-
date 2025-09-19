package com.Rishabh.Payloads.dto;

import com.Rishabh.domain.PaymentType;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Builder
@Data
public class RefundDto {

    private Long id;
    private OrderDto order;
    private Long orderId;
    private  String reason;
    private Double amount;
//    private ShiftReport shiftReport;
    private  Long shiftReportId;
    private UserDto cashier;
    private String cahierName;
    private BranchDto branch;
    private Long branchId;
    private PaymentType paymentType;
    private LocalDateTime createdAt;
}
