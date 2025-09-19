package com.Rishabh.Service;

import com.Rishabh.Entity.User;
import com.Rishabh.Payloads.dto.BranchDto;
import com.Rishabh.exception.UserException;

import java.util.List;

public interface BranchService {
    BranchDto createBranch(BranchDto branchDto) throws UserException;
    BranchDto updateBranch( Long id , BranchDto branchDto ) throws UserException;
    void deleteBranch( Long id) throws UserException;
    List<BranchDto>getAllBranchesByStoreId(Long storeId);
    BranchDto getBranchById(Long id) throws UserException;
    List<BranchDto>getAllBranch();

}
