package com.Rishabh.Controller;

import com.Rishabh.Entity.User;
import com.Rishabh.Payloads.dto.ProductDto;
import com.Rishabh.Payloads.response.ApiResponse;
import com.Rishabh.Service.ProductServices;
import com.Rishabh.Service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductServices productServices;
    private final UserService userService;

    @PostMapping("/add")
    public ResponseEntity<ProductDto> createProduct(@RequestBody ProductDto productDto ,
                                                    @RequestHeader("Authorization") String jwt) throws Exception {
        User user = this.userService.getUserFromJwtToken(jwt);
        return ResponseEntity.ok(this.productServices.createProduct(productDto , user));

    }

    @GetMapping("/store/{storeId}")
    public ResponseEntity<List<ProductDto>> getProductByStoreId(@PathVariable Long storeId,
                                                                @RequestHeader("Authorization") String jwt){
        return  ResponseEntity.ok(this.productServices.getProductByStoreId(storeId));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<ProductDto> update(@PathVariable Long id,
                                             @RequestBody ProductDto productDto,
                                             @RequestHeader("Authorization") String jwt) throws Exception {
        return ResponseEntity.ok(this.productServices.updateProduct(id ,productDto , userService.getUserFromJwtToken(jwt) ));
    }


    @DeleteMapping("/delete/{id}")
    public ResponseEntity<ApiResponse> delete(@PathVariable Long id,
                                              @RequestHeader("Authorization") String jwt) throws Exception {
        this.productServices.deleteProduct(id , userService.getUserFromJwtToken(jwt));
        ApiResponse apiResponse = new ApiResponse();
        apiResponse.setMessage("product deleted successfully");
         return ResponseEntity.ok(apiResponse);
    }
    @GetMapping("/store/{storeId}/search")
    public ResponseEntity<List<ProductDto>> getProductByKeyword(@PathVariable Long storeId,
                                                                @RequestParam String keyword,
                                                                @RequestHeader("Authorization") String jwt){
       return ResponseEntity.ok(this.productServices.searchByKeyword(storeId , keyword));
    }

}
