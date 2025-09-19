package com.Rishabh.Service.impl;

import com.Rishabh.Entity.Branch;
import com.Rishabh.Entity.Order;
import com.Rishabh.Entity.Refund;
import com.Rishabh.Entity.User;
import com.Rishabh.Payloads.dto.RefundDto;
import com.Rishabh.Repository.OrderRepo;
import com.Rishabh.Repository.RefundRepo;
import com.Rishabh.Service.RefundService;
import com.Rishabh.Service.UserService;
import com.Rishabh.exception.UserException;
import com.Rishabh.mapper.RefundMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RefundServiceImpl implements RefundService {

    private final UserService userService;
    private final RefundRepo refundRepo;
    private final OrderRepo orderRepo;

    @Override
    public RefundDto createRefund(RefundDto refundDto) throws Exception {
        User cashier = this.userService.getCurrentUser();
        Order order = this.orderRepo.findById(refundDto.getOrderId()).orElseThrow(() -> new UserException("Order not found"));
        Branch branch = order.getBranch();
        Refund createdRefund = Refund.builder()
                .order(order)
                .cashier(cashier)
                .branch(branch)
                .reason(refundDto.getReason())
                .amount(refundDto.getAmount())
                .createdAt(LocalDateTime.now())
                .build();
        Refund savedRefund = this.refundRepo.save(createdRefund);
        return RefundMapper.toDto(savedRefund);
    }

    @Override
    public List<RefundDto> getAllRefund() throws Exception {
        List<Refund> all = this.refundRepo.findAll();
        return all.stream().map(RefundMapper::toDto).collect(Collectors.toList());
    }

    @Override
    public List<RefundDto> getRefundByCashier(Long cashierId) throws Exception {
        User cashier = this.userService.getUserById(cashierId);
       return this.refundRepo.findByCashierId(cashier.getId()).stream().map(RefundMapper::toDto).collect(Collectors.toList());

    }

    @Override
    public List<RefundDto> getRefundByShiftReport(Long shiftReportId) throws Exception {

        return  this.refundRepo.findByShiftReportId(shiftReportId).stream().map(RefundMapper::toDto).collect(Collectors.toList());
    }

    @Override
    public List<RefundDto> getRefundByCashierAndDateRange(Long cashierId, LocalDateTime startDate, LocalDateTime end) throws Exception {

        return this.refundRepo.findByCashierIdAndCreatedAtBetween(cashierId, startDate, end)
                .stream().map(RefundMapper::toDto).collect(Collectors.toList());
    }

    @Override
    public List<RefundDto> getRefundByBranchId(Long branchId) throws Exception {
        return this.refundRepo.findByBranchId(branchId).stream().map(RefundMapper::toDto).collect(Collectors.toList());
    }

    @Override
    public RefundDto getRefundById(Long refundId) throws Exception {
        Refund refundFound = this.refundRepo.findById(refundId).orElseThrow(() -> new UserException("refund not found"));
     return RefundMapper.toDto(refundFound);
    }

    @Override
    public void deleteRefund(Long refundId) throws UserException {
        Refund refundFound = this.refundRepo.findById(refundId).orElseThrow(() -> new UserException("refund not found"));
          this.refundRepo.deleteById(refundFound.getId());
    }
}
