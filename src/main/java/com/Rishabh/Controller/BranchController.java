package com.Rishabh.Controller;

import com.Rishabh.Payloads.dto.BranchDto;
import com.Rishabh.Payloads.response.ApiResponse;
import com.Rishabh.Service.BranchService;
import com.Rishabh.Service.UserService;
import com.Rishabh.exception.UserException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/branch")
@RequiredArgsConstructor
public class BranchController {

    private final BranchService branchService;
    private final UserService userService;


    @PostMapping("/add")
    public ResponseEntity<BranchDto> createBranch(@RequestBody BranchDto branchDto) throws UserException {
        BranchDto created = this.branchService.createBranch(branchDto);
        return ResponseEntity.ok(created);
    }

    @GetMapping("/{id}")
    public ResponseEntity<BranchDto> getBranchById(@PathVariable Long id) throws UserException {
        BranchDto branchById = this.branchService.getBranchById(id);
        return ResponseEntity.ok(branchById);
    }

    @GetMapping("/store/{storeId}")
    public ResponseEntity<List<BranchDto>> getBranchByStoreId(@PathVariable Long storeId) throws UserException {
        List<BranchDto> branchById = this.branchService.getAllBranchesByStoreId(storeId);
        return ResponseEntity.ok(branchById);
    }

    @GetMapping("/")
    public ResponseEntity<List<BranchDto>> getAllBranch() throws UserException {
        List<BranchDto> branchById = this.branchService.getAllBranch();
        return ResponseEntity.ok(branchById);
    }
    @PutMapping("/update/{id}")
    public ResponseEntity<BranchDto> updateBranch(@PathVariable Long id
            ,@RequestBody BranchDto branchDto) throws UserException {
        BranchDto created = this.branchService.updateBranch(id , branchDto );
        return ResponseEntity.ok(created);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<ApiResponse> deleteBranch(@PathVariable Long id
            ) throws UserException {
         ApiResponse response = new ApiResponse();
         response.setMessage("Branch deleted successfully");
        this.branchService.deleteBranch(id);
        return ResponseEntity.ok(response);
    }



}
