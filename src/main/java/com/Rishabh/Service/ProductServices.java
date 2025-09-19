package com.Rishabh.Service;

import com.Rishabh.Entity.User;
import com.Rishabh.Payloads.dto.ProductDto;

import java.util.List;

public interface ProductServices {

    ProductDto createProduct(ProductDto productDto , User user) throws Exception;
    ProductDto updateProduct(Long id,ProductDto productDto , User user) throws Exception;
    void deleteProduct(Long id , User user) throws Exception;
    List<ProductDto> getProductByStoreId(Long storeId);
    List<ProductDto> searchByKeyword(Long storeId , String keyword);
}
