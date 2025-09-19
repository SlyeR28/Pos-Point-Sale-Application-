package com.Rishabh.Controller;

import com.Rishabh.Payloads.dto.ShiftReportDto;
import com.Rishabh.Service.ShiftReportService;
import com.Rishabh.exception.UserException;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/shiftReport")
@RequiredArgsConstructor
public class ShiftReportController {

    private final ShiftReportService shiftReportService;

    @PostMapping("/start")
    public ResponseEntity<ShiftReportDto> startShift() throws Exception {
        ShiftReportDto shiftReportDto = this.shiftReportService.startShift();
        return ResponseEntity.ok(shiftReportDto);
    }

    @PatchMapping("/end")
    public ResponseEntity<ShiftReportDto>endShift() throws Exception {
        return ResponseEntity.ok(this.shiftReportService.endShift(null , null));
    }

    @GetMapping("/current")
    public ResponseEntity<ShiftReportDto>getCurrentShiftProgress() throws Exception {
        return ResponseEntity.ok(this.shiftReportService.getCurrentShiftProgress(null));
    }

    @GetMapping("/cashier/{cashierId}/by-Date")
    public ResponseEntity<ShiftReportDto>getShiftReportByDate(@PathVariable Long cashierId,
                                                              @RequestParam @DateTimeFormat (iso = DateTimeFormat.ISO.DATE) LocalDateTime startedDate) throws Exception {
        return ResponseEntity.ok(this.shiftReportService.getShiftByCashierAndDate(cashierId , startedDate));

    }

    @GetMapping("/cashier/{cashierId}")
    public ResponseEntity<List<ShiftReportDto>>getReportByCashier(@PathVariable Long cashierId) throws UserException {
        return ResponseEntity.ok(this.shiftReportService.getShiftReportsByCashierId(cashierId));
    }

    @GetMapping("/get")
    public ResponseEntity<List<ShiftReportDto>> getAllReport()throws Exception{
        return ResponseEntity.ok(this.shiftReportService.getAllShiftReport());
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<ShiftReportDto> getReportById(@PathVariable Long id) throws Exception {
        return ResponseEntity.ok(this.shiftReportService.getShiftReportById(id));
    }



}
