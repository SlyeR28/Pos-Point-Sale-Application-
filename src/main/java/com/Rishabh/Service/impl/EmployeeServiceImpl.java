package com.Rishabh.Service.impl;

import com.Rishabh.Entity.Branch;
import com.Rishabh.Entity.Store;
import com.Rishabh.Entity.User;
import com.Rishabh.Payloads.dto.UserDto;
import com.Rishabh.Repository.BranchRepo;
import com.Rishabh.Repository.StoreRepo;
import com.Rishabh.Repository.UserRepo;
import com.Rishabh.Service.EmployeeService;
import com.Rishabh.domain.UserRole;
import com.Rishabh.exception.UserException;
import com.Rishabh.mapper.UserMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Service
public class EmployeeServiceImpl implements EmployeeService {

    private final UserRepo userRepo;
    private final StoreRepo storeRepo;
    private final BranchRepo branchRepo;
    private final PasswordEncoder passwordEncoder;


    @Override
    public UserDto createStoreEmployee(UserDto employee, Long storeId) throws Exception {
        Store store = this.storeRepo.findById(storeId).orElseThrow(() -> new UserException("store not found.."));

        Branch branch = null;
        if(employee.getRole() == UserRole.ROLE_BRANCH_MANAGER){
            if(employee.getBranchId() == null){
                throw  new Exception("Branch id is required to create branch manager");
            }
            branch = this.branchRepo.findById(employee.getBranchId()).orElseThrow(() -> new UserException("branch not found"));
        }
        User user = UserMapper.toEntity(employee);
        user.setStore(store);
        user.setBranch(branch);
        user.setPassword(passwordEncoder.encode(employee.getPassword()));

        User saved = this.userRepo.save(user);
        if(employee.getRole() == UserRole.ROLE_BRANCH_MANAGER && branch != null){
            branch.setManager(saved);
            this.branchRepo.save(branch);
        }
        return UserMapper.toDto(saved);
    }

    @Override
    public UserDto createBranchEmployee(UserDto employee, Long branchId) throws Exception {
        Branch branch = this.branchRepo.findById(branchId).orElseThrow(() -> new UserException("Branch not found"));
        if(employee.getRole() == UserRole.ROLE_BRANCH_CASHIER ||
          employee.getRole() == UserRole.ROLE_BRANCH_MANAGER){
            User user = UserMapper.toEntity(employee);
            user.setBranch(branch);
            user.setPassword(passwordEncoder.encode(employee.getPassword()));
            return UserMapper.toDto(userRepo.save(user));
        }
        throw new Exception("Branch role not supported");
    }

    @Override
    public UserDto updateEmployee(Long employeeId, UserDto employeeDetails) throws UserException {
        User existingEmployee = this.userRepo.findById(employeeId).orElseThrow(()-> new UserException("employee not exists"));
       Branch branch =  this.branchRepo.findById(employeeDetails.getBranchId()).orElseThrow(() -> new UserException("branch mot found"));
          existingEmployee.setEmail(employeeDetails.getEmail());
          existingEmployee.setFullName(existingEmployee.getFullName());
          existingEmployee.setPassword(employeeDetails.getPassword());
          existingEmployee.setRole(employeeDetails.getRole());
          existingEmployee.setBranch(branch);

        return UserMapper.toDto(userRepo.save(existingEmployee));
    }

    @Override
    public void  deleteEmployee(Long employeeId) throws UserException {
        User employee = this.userRepo.findById(employeeId).orElseThrow(() -> new UserException("employee not found by given id"));
         this.userRepo.deleteById(employee.getId());
    }

    @Override
    public List<UserDto> findStoreEmployee(Long storeId, UserRole role) throws UserException {
        Store store = this.storeRepo.findById(storeId).orElseThrow(() -> new UserException("store not found"));
        List<User> byStore = this.userRepo.findByStore(store).stream().filter(
                user -> role==null || user.getRole()==role).collect(Collectors.toList());
        return byStore.stream().map(UserMapper::toDto).collect(Collectors.toList());
    }

    @Override
    public List<UserDto> findBranchEmployee(Long BranchId, UserRole role) throws UserException {
         Branch branch = this.branchRepo.findById(BranchId).orElseThrow(() -> new UserException("Branch not found by given branch id"));
        List<User> byBranchId = this.userRepo.findByBranchId(branch.getId()).stream().filter(
                user -> role == null || user.getRole() == role).collect(Collectors.toList());

         return byBranchId.stream().map(UserMapper::toDto).collect(Collectors.toList());
    }
}
