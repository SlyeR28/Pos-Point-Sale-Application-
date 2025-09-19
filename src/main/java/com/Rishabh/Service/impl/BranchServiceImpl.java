package com.Rishabh.Service.impl;

import com.Rishabh.Entity.Branch;
import com.Rishabh.Entity.Store;
import com.Rishabh.Entity.User;
import com.Rishabh.Payloads.dto.BranchDto;
import com.Rishabh.Repository.BranchRepo;
import com.Rishabh.Repository.StoreRepo;
import com.Rishabh.Service.BranchService;
import com.Rishabh.Service.UserService;
import com.Rishabh.exception.UserException;
import com.Rishabh.mapper.BranchMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BranchServiceImpl implements BranchService {

    private final BranchRepo branchRepo;
    private final StoreRepo storeRepo;
    private final UserService userService;

    @Override
    public BranchDto createBranch(BranchDto branchDto) throws UserException {
        User currentUser = this.userService.getCurrentUser();
        Store store = this.storeRepo.findByStoreAdmin_Id(currentUser.getId());

        Branch branch = BranchMapper.toEntity(branchDto , store);
        Branch save = this.branchRepo.save(branch);
        return BranchMapper.toDto(save);
    }

    @Override
    public BranchDto updateBranch(Long id, BranchDto branchDto) throws UserException {
        Branch existingBranch = this.branchRepo.findById(id).orElseThrow(() -> new UserException("branch not found"));
         existingBranch.setName(branchDto.getName());
         existingBranch.setWorkingDays(branchDto.getWorkingDays());
         existingBranch.setEmail(branchDto.getEmail());
         existingBranch.setPhone(branchDto.getPhone());
         existingBranch.setAddress(branchDto.getAddress());
         existingBranch.setOpenTime(branchDto.getOpenTime());
         existingBranch.setCloseTime(branchDto.getCloseTime());
         existingBranch.setUpdatedAt(LocalDateTime.now());

         Branch updatedBranch = this.branchRepo.save(existingBranch);
         return BranchMapper.toDto(updatedBranch);
    }

    @Override
    public void deleteBranch(Long id) throws UserException {
        Branch existingBranch = this.branchRepo.findById(id).orElseThrow(() -> new UserException("branch not found"));
        this.branchRepo.delete(existingBranch);

    }

    @Override
    public List<BranchDto> getAllBranchesByStoreId(Long storeId) {
        List<Branch> byStoreId = this.branchRepo.findByStoreId(storeId);
        return byStoreId.stream().map(BranchMapper::toDto).collect(Collectors.toList());
    }

    @Override
    public BranchDto getBranchById(Long id) throws UserException {
        Branch existingBranch = this.branchRepo.findById(id).orElseThrow(() -> new UserException("branch not found"));
        return BranchMapper.toDto(existingBranch);
    }

    @Override
    public List<BranchDto> getAllBranch() {
        List<Branch> all = this.branchRepo.findAll();
        return all.stream().map(BranchMapper::toDto).collect(Collectors.toList());
    }
}
