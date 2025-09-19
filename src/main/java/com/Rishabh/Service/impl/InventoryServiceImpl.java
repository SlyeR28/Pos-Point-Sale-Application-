package com.Rishabh.Service.impl;

import com.Rishabh.Entity.Branch;
import com.Rishabh.Entity.Inventory;
import com.Rishabh.Entity.Product;
import com.Rishabh.Payloads.dto.InventoryDto;
import com.Rishabh.Repository.BranchRepo;
import com.Rishabh.Repository.InventoryRepo;
import com.Rishabh.Repository.ProductRepo;
import com.Rishabh.Service.InventoryService;
import com.Rishabh.exception.UserException;
import com.Rishabh.mapper.InventoryMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class InventoryServiceImpl implements InventoryService {


    private final InventoryRepo inventoryRepo;
    private final BranchRepo branchRepoRepo;
    private final ProductRepo productRepo;



    @Override
    public InventoryDto createInventory(InventoryDto inventoryDto) throws UserException {
        Branch exists = this.branchRepoRepo.findById(inventoryDto.getBranchId()).
                orElseThrow(()-> new UserException("Branch not found"));
        Product product = this.productRepo.findById(inventoryDto.getProductId())
                .orElseThrow(()-> new UserException("Product not found"));
        Inventory inventory = InventoryMapper.toEntity(inventoryDto ,exists , product);
       Inventory savedInventory = this.inventoryRepo.save(inventory);
       return    InventoryMapper.toDto(savedInventory);
    }

    @Override
    public InventoryDto updateInventory(Long id,InventoryDto inventoryDto) throws UserException {
        Inventory inventory = this.inventoryRepo.findById(id).
                orElseThrow(() -> new UserException("inventory not found "));
                           inventory.setQuantity(inventoryDto.getQuantity());
                 Inventory updatedInventory = this.inventoryRepo.save(inventory);
                 return  InventoryMapper.toDto(updatedInventory);
    }

    @Override
    public void deleteInventory(Long id) throws UserException {
          Inventory inventory = this.inventoryRepo.findById(id).
                  orElseThrow(() -> new UserException("inventory not found "));
          this.inventoryRepo.delete(inventory);
    }

    @Override
    public InventoryDto getInventoryById(Long id) throws UserException {
          Inventory inventory = this.inventoryRepo.findById(id).
                            orElseThrow(() -> new UserException("inventory not found "));
          return InventoryMapper.toDto(inventory);

    }

    @Override
    public List<InventoryDto> getAllInventory() {
        List<Inventory> inventories = this.inventoryRepo.findAll();
        return inventories.stream().map(InventoryMapper::toDto).collect(Collectors.toList());
    }

    @Override
    public InventoryDto getInventoryByProductIdAndBranchId(Long productId, Long branchId) throws UserException {
        Product product = this.productRepo.findById(productId)
                .orElseThrow(() -> new UserException("Product not found"));
        Branch exists = this.branchRepoRepo.findById(branchId).
                orElseThrow(() -> new UserException("Branch not found"));
        Inventory inventory = this.inventoryRepo.findByProductIdAndBranchId(product.getId() , exists.getId());
        return InventoryMapper.toDto(inventory);
    }

    @Override
    public List<InventoryDto> getAllInventoryByBranchId(Long branchId) throws UserException {
          Branch exists = this.branchRepoRepo.findById(branchId).
                  orElseThrow(() -> new UserException("Branch not found"));
        List<Inventory> byBranchId = this.inventoryRepo.findByBranchId(exists.getId());
        return  byBranchId.stream().map(InventoryMapper::toDto).collect(Collectors.toList());
    }
}
