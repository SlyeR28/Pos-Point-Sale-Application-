package com.Rishabh.Controller;

import com.Rishabh.Entity.User;
import com.Rishabh.Payloads.dto.StoreDto;
import com.Rishabh.Payloads.response.ApiResponse;
import com.Rishabh.Service.StoreService;
import com.Rishabh.Service.UserService;
import com.Rishabh.domain.StoreStatus;
import com.Rishabh.exception.UserException;
import com.Rishabh.mapper.StoreMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/store")
public class StoreController {

    private final StoreService storeService;
    private final UserService userService;


    @PostMapping("/add")
    public ResponseEntity<StoreDto> createStore(@RequestBody StoreDto storeDto,
                                                @RequestHeader("Authorization") String jwt) throws UserException {

        User user = this.userService.getUserFromJwtToken(jwt);
        return ResponseEntity.ok(storeService.createStore(storeDto , user));

    }

    @GetMapping("/")
    public ResponseEntity<List<StoreDto>> getAllStore(@RequestHeader("Authorization") String jwt) throws UserException {
        return ResponseEntity.ok(storeService.getAllStore());
    }

    @GetMapping("/admin")
    public ResponseEntity<StoreDto> getStoreByAdmin(@RequestHeader("Authorization") String jwt) throws UserException {
        return ResponseEntity.ok(StoreMapper.toDto(this.storeService.getStoreByAdmin()));
    }

    @GetMapping("/employee")
    public ResponseEntity<StoreDto> getStoreByEmployee(@RequestHeader("Authorization") String jwt) throws UserException {
        return ResponseEntity.ok(this.storeService.getStoreByEmployee());
    }

    @PutMapping("/{id}")
    public ResponseEntity<StoreDto>updateStore(@PathVariable Long id,
                                               @RequestBody StoreDto storeDto) throws UserException {
      return ResponseEntity.ok(storeService.updateStore(id , storeDto));
    }

    @PutMapping("/{id}/moderate")
    public ResponseEntity<StoreDto> moderateStore(@PathVariable Long id ,
                                                  @RequestParam StoreStatus status ,
                                                  @RequestBody StoreDto storeDto) throws UserException {

        return ResponseEntity.ok(this.storeService.moderateStore(id ,status));

    }

    @GetMapping("/{id}")
    public ResponseEntity<StoreDto> getStoreById(@PathVariable Long id,
                                                 @RequestHeader("Authorization") String jwt) throws UserException {
        return ResponseEntity.ok(storeService.getStoreById(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse> deleteStore(@PathVariable Long id) throws UserException {
        this.storeService.deleteStore(id);
        ApiResponse response = new ApiResponse();
        response.setMessage("store deleted Successfully");
        return ResponseEntity.ok(response);
    }

}
