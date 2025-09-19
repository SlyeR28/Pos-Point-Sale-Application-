package com.Rishabh.Service;

import com.Rishabh.Entity.Refund;
import com.Rishabh.Payloads.dto.RefundDto;
import com.Rishabh.exception.UserException;
import org.springframework.cglib.core.Local;

import java.sql.Ref;
import java.time.LocalDateTime;
import java.util.List;

public interface RefundService {

    RefundDto createRefund(RefundDto refundDto) throws  Exception;
    List<RefundDto> getAllRefund() throws Exception;
   List<RefundDto>getRefundByCashier(Long cashierId) throws Exception;
    List<RefundDto> getRefundByShiftReport(Long shiftReportId)throws Exception;
    List<RefundDto> getRefundByCashierAndDateRange(Long cashierId ,
                                                   LocalDateTime startDate ,
                                                   LocalDateTime end)throws Exception;
    List<RefundDto>getRefundByBranchId(Long branchId) throws Exception;
    RefundDto getRefundById(Long refundId) throws Exception;
    void deleteRefund(Long refundId) throws UserException;

}
