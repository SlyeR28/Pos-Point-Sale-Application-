package com.Rishabh.Service;

import com.Rishabh.Payloads.dto.UserDto;
import com.Rishabh.domain.UserRole;
import com.Rishabh.exception.UserException;

import java.util.List;

public interface EmployeeService {
  UserDto createStoreEmployee(UserDto employee , Long storeId) throws Exception;
  UserDto createBranchEmployee(UserDto employee , Long branchId) throws Exception;
  UserDto updateEmployee(Long employeeId , UserDto employeeDetails) throws UserException;
  void deleteEmployee(Long employeeId) throws UserException;
  List<UserDto> findStoreEmployee(Long storeId , UserRole role) throws UserException;
  List<UserDto> findBranchEmployee(Long BranchId , UserRole role) throws UserException;


}
