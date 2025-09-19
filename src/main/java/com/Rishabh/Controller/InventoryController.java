package com.Rishabh.Controller;

import com.Rishabh.Payloads.dto.InventoryDto;
import com.Rishabh.Payloads.response.ApiResponse;
import com.Rishabh.Service.InventoryService;
import com.Rishabh.exception.UserException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RequiredArgsConstructor
@RestController
@RequestMapping("/api/inventories")
public class InventoryController {

    private final InventoryService inventoryService;


    @PostMapping("/add")
    public ResponseEntity<InventoryDto> createInventory(@RequestBody InventoryDto inventoryDto) throws UserException {
      return ResponseEntity.ok(this.inventoryService.createInventory(inventoryDto));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<InventoryDto> updateInventory(@RequestBody InventoryDto inventoryDto,
                                                        @PathVariable Long id) throws UserException {
        return ResponseEntity.ok(this.inventoryService.updateInventory(id , inventoryDto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<InventoryDto> getInventoryById(@PathVariable Long id) throws UserException {
        return ResponseEntity.ok(this.inventoryService.getInventoryById(id));
    }
    @GetMapping("/all")
    public ResponseEntity<List<InventoryDto>> getAllInventory() throws UserException {
        List<InventoryDto> allInventory = this.inventoryService.getAllInventory();
         return  ResponseEntity.ok(allInventory);
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<ApiResponse> deleteInventory(@PathVariable Long id) throws UserException {
        ApiResponse response = new ApiResponse();
        response.setMessage("Inventory deleted Successfully");
        this.inventoryService.deleteInventory(id);
        return ResponseEntity.ok(response);
    }


    @GetMapping("/branch/{branchId}")
    public ResponseEntity<List<InventoryDto>>getInventoryByBranchId(@RequestBody InventoryDto inventoryDto
            ,@PathVariable Long branchId) throws UserException {
        List<InventoryDto> inventoryDtoList = this.inventoryService.getAllInventoryByBranchId(branchId);
        return ResponseEntity.ok(inventoryDtoList);

    }
    @GetMapping("/product/{productId}/branch/{branchId}")
    public ResponseEntity<InventoryDto> getInventoryByProductAndBranchId(@PathVariable Long productId ,
                                                                         @PathVariable Long branchId) throws UserException {
        return ResponseEntity.ok(this.inventoryService.getInventoryByProductIdAndBranchId(productId , branchId));
    }
}
