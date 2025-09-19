package com.Rishabh.Controller;

import com.Rishabh.Payloads.dto.RefundDto;
import com.Rishabh.Payloads.response.ApiResponse;
import com.Rishabh.Service.RefundService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/refund")
@RequiredArgsConstructor
public class RefundController {

    private  final RefundService refundService;


    @PostMapping("/create")
    public ResponseEntity<RefundDto>createRefund(@RequestBody RefundDto refundDto) throws Exception {
        RefundDto refund = this.refundService.createRefund(refundDto);
        return ResponseEntity.ok(refund);
    }

    @GetMapping("/all")
    public ResponseEntity<List<RefundDto>>getAllRefund() throws Exception {
        List<RefundDto> refund = this.refundService.getAllRefund();
        return ResponseEntity.ok(refund);
    }

    @GetMapping("/cashier/{cashierId}")
    public ResponseEntity<List<RefundDto>>getRefundByCashier(@PathVariable Long cashierId) throws Exception {
        List<RefundDto> refund = this.refundService.getRefundByCashier(cashierId);
        return ResponseEntity.ok(refund);
    }

    @GetMapping("/shiftReport/{shiftId}")
    public ResponseEntity<List<RefundDto>>getRefundByShiftReport(@PathVariable Long shiftId) throws Exception {
        List<RefundDto> refund = this.refundService.getRefundByShiftReport(shiftId);
        return ResponseEntity.ok(refund);
    }

    @GetMapping("/cashierdate/{cashierId}")
    public ResponseEntity<List<RefundDto>>getRefundByCashierBetweenDate(@PathVariable Long cashierId ,
                                                                        @RequestParam @DateTimeFormat
                                                                                (iso = DateTimeFormat.ISO.DATE_TIME)
                                                                        LocalDateTime start,
                                                                        @RequestParam @DateTimeFormat
                                                                                (iso = DateTimeFormat.ISO.DATE_TIME)
                                                                            LocalDateTime end) throws Exception {
        List<RefundDto> refund = this.refundService.getRefundByCashierAndDateRange(cashierId , start , end);
        return ResponseEntity.ok(refund);
    }

    @GetMapping("/branch/{branchId}")
    public ResponseEntity<List<RefundDto>>getRefundByBranch(@PathVariable Long branchId) throws Exception {
        List<RefundDto> refund = this.refundService.getRefundByBranchId(branchId);
        return ResponseEntity.ok(refund);
    }

    @GetMapping("/{id}")
    public ResponseEntity<RefundDto>getRefundById(@PathVariable Long id) throws Exception {
        RefundDto refund = this.refundService.getRefundById(id);
        return ResponseEntity.ok(refund);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<ApiResponse>deleteRefund(@PathVariable Long id ) throws Exception {
        ApiResponse refund = new ApiResponse();
        refund.setMessage("refund deleted successfully");
         this.refundService.deleteRefund(id);
        return ResponseEntity.ok(refund);
    }

}
