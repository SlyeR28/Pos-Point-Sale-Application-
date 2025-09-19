package com.Rishabh.Service;

import com.Rishabh.Payloads.dto.ShiftReportDto;
import com.Rishabh.exception.UserException;

import java.time.LocalDateTime;
import java.util.List;

public interface ShiftReportService {
    ShiftReportDto startShift() throws Exception;

    ShiftReportDto endShift(Long shiftReportId , LocalDateTime end)throws Exception;

    ShiftReportDto getShiftReportById(Long id) throws Exception;

    List<ShiftReportDto>getAllShiftReport();

    List<ShiftReportDto> getShiftReportsByCashierId(Long cashierId) throws UserException;
    ShiftReportDto getCurrentShiftProgress(Long cashierId) throws Exception;
    ShiftReportDto getShiftByCashierAndDate(Long cashierId , LocalDateTime date) throws Exception;


}
