package com.Rishabh.Controller;

import com.Rishabh.Payloads.dto.CategoryDto;
import com.Rishabh.Payloads.response.ApiResponse;
import com.Rishabh.Service.CategoryService;
import com.Rishabh.exception.UserException;
import lombok.RequiredArgsConstructor;
import okhttp3.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService categoryService;

    @PostMapping("/")
    public ResponseEntity<CategoryDto> createCategory( @RequestBody CategoryDto categoryDto) throws UserException {
        return ResponseEntity.ok(this.categoryService.createCategory(categoryDto));
    }

    @GetMapping("/store/{storeId}")
    public ResponseEntity<List<CategoryDto>> getCategoriesByStoreId(@PathVariable Long storeId
            ) throws UserException {
        return ResponseEntity.ok(this.categoryService.getCategoriesByStore(storeId));
    }


    @PutMapping("/{id}")
    public ResponseEntity<CategoryDto>updateCategory( @RequestBody CategoryDto categoryDto,
                                                      @PathVariable Long id

            ) throws UserException {

        return ResponseEntity.ok(this.categoryService.updateCategory(id, categoryDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse> deleteCategory(@PathVariable Long id){
        ApiResponse response = new ApiResponse();
        response.setMessage("category deleted successfully");
        return ResponseEntity.ok(response);

    }


}
