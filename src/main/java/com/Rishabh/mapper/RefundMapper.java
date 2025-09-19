package com.Rishabh.mapper;

import com.Rishabh.Entity.Refund;
import com.Rishabh.Payloads.dto.RefundDto;

public class RefundMapper {
     public static RefundDto toDto(Refund refund){
         return RefundDto.builder()
                 .id(refund.getId())
                 .orderId(refund.getId())
                 .reason(refund.getReason())
                 .amount(refund.getAmount())
                 .cahierName(refund.getCashier().getFullName())
                 .branchId(refund.getBranch().getId())
                 .shiftReportId(refund.getShiftReport().getId())
                 .createdAt(refund.getCreatedAt())
                 .build();
     }

}
