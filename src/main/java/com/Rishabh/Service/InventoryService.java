package com.Rishabh.Service;

import com.Rishabh.Payloads.dto.InventoryDto;
import com.Rishabh.exception.UserException;

import java.util.List;

public interface InventoryService {
    InventoryDto createInventory(InventoryDto inventoryDto) throws UserException;
    InventoryDto updateInventory(Long id , InventoryDto inventoryDto) throws UserException;
    void deleteInventory(Long id) throws UserException;
    InventoryDto getInventoryById(Long id) throws UserException;
    List<InventoryDto> getAllInventory();
    InventoryDto getInventoryByProductIdAndBranchId(Long productId , Long branchId) throws UserException;
    List<InventoryDto> getAllInventoryByBranchId(Long branchId) throws UserException;
}
