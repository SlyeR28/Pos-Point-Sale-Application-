package com.Rishabh.Controller;

import com.Rishabh.Entity.User;
import com.Rishabh.Payloads.dto.UserDto;
import com.Rishabh.Payloads.response.ApiResponse;
import com.Rishabh.Service.EmployeeService;
import com.Rishabh.domain.UserRole;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/employee")
public class EmployeeController {

    private final EmployeeService employeeService;

    @PostMapping("/store/{storeId}")
    public ResponseEntity<UserDto> createStoreEmployee(@RequestBody UserDto userDto , @PathVariable Long storeId) throws Exception {
         UserDto employee = this.employeeService.createStoreEmployee(userDto, storeId);
         return ResponseEntity.ok(employee);
    }

    @PostMapping("/branch/{branchId}")
    public ResponseEntity<UserDto> createBranchEmployee(@RequestBody UserDto userDto , @PathVariable Long branchId) throws Exception {
        UserDto employee = this.employeeService.createBranchEmployee(userDto , branchId);
        return ResponseEntity.ok(employee);
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserDto> updateEmployee(@RequestBody UserDto userDto , @PathVariable Long id) throws Exception {
        UserDto employee = this.employeeService.updateEmployee(id, userDto);
        return ResponseEntity.ok(employee);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse>  deleteEmployee(@PathVariable Long id) throws Exception {
        this.employeeService.deleteEmployee(id);
        ApiResponse response = new ApiResponse();
        response.setMessage("employee deleted successfully");
        return ResponseEntity.ok(response);
    }

    @GetMapping("/store/{storeId}")
    public ResponseEntity<List<UserDto>> getStoreEmployee(@PathVariable Long storeId,
                                                          @RequestParam(required = false) UserRole role) throws Exception {
        List<UserDto> storeEmployee = this.employeeService.findStoreEmployee(storeId, role);
        return ResponseEntity.ok(storeEmployee);
    }

    @GetMapping("/branch/{branchId}")
    public ResponseEntity<List<UserDto>>getBranchEmployee(@PathVariable Long branchId,
                                                     @RequestParam(required = false) UserRole role) throws Exception {
        List<UserDto> employee = this.employeeService.findBranchEmployee( branchId , role);
        return ResponseEntity.ok(employee);
    }


}
