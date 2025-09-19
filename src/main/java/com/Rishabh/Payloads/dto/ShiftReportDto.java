package com.Rishabh.Payloads.dto;

import com.Rishabh.Entity.*;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
public class ShiftReportDto {

    private Long id;

    private LocalDateTime shiftStart;
    private LocalDateTime shiftEnd;
    private Double totalSales;
    private Double totalRefunds;
    private int totalOrders;
    private UserDto cashier;
    private Long cashierId;
    private Double netSale;

    private BranchDto branch;
     private Long branchId;
    private List<PaymentSummary> paymentSummaries;

    private List<ProductDto>topSellingProduct;


    private List<OrderDto> recentOrder;

    private List<RefundDto>refunds;
}
