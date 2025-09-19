package com.Rishabh.mapper;

import com.Rishabh.Entity.Order;
import com.Rishabh.Entity.Product;
import com.Rishabh.Entity.Refund;
import com.Rishabh.Entity.ShiftReport;
import com.Rishabh.Payloads.dto.OrderDto;
import com.Rishabh.Payloads.dto.ProductDto;
import com.Rishabh.Payloads.dto.RefundDto;
import com.Rishabh.Payloads.dto.ShiftReportDto;

import java.util.List;
import java.util.stream.Collectors;

public class ShiftReportMapper {

    public static ShiftReportDto toDto(ShiftReport report){
        return ShiftReportDto.builder()
                .id(report.getId())
                .shiftEnd(report.getShiftEnd())
                .shiftStart(report.getShiftStart())
                .totalSales(report.getTotalSales())
                .totalRefunds(report.getTotalRefunds())
                .totalOrders(report.getTotalOrders())
                .netSale(report.getNetSale())
                .cashier(UserMapper.toDto(report.getCashier()))
                .cashierId(report.getCashier().getId())
                .branch(BranchMapper.toDto(report.getBranch()))
                .branchId(report.getBranch().getId())
                .recentOrder(mapOrders(report.getRecentOrder()))
                .topSellingProduct(mapProducts(report.getTopSellingProduct()))
                .refunds(mapRefunds(report.getRefunds()))
                .paymentSummaries(report.getPaymentSummaries())
                .build();
    }

    private static List<RefundDto> mapRefunds(List<Refund> refunds) {
        if(refunds == null || refunds.isEmpty())return null;

        return refunds.stream().map(RefundMapper::toDto).collect(Collectors.toList());
    }

    private static List<ProductDto> mapProducts(List<Product> topSellingProduct) {
       if(topSellingProduct == null || topSellingProduct.isEmpty())return null;

       return topSellingProduct.stream().map(ProductMapper::toDto).collect(Collectors.toList());
    }

    private static List<OrderDto> mapOrders(List<Order> recentOrder) {
        if(recentOrder == null || recentOrder.isEmpty())return null;

        return recentOrder.stream().map(OrderMapper::toDto).collect(Collectors.toList());
    }
}
