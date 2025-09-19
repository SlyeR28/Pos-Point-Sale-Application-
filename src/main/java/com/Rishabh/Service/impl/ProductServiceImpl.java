package com.Rishabh.Service.impl;

import com.Rishabh.Entity.Category;
import com.Rishabh.Entity.Product;
import com.Rishabh.Entity.Store;
import com.Rishabh.Entity.User;
import com.Rishabh.Payloads.dto.ProductDto;
import com.Rishabh.Repository.CategoryRepo;
import com.Rishabh.Repository.ProductRepo;
import com.Rishabh.Repository.StoreRepo;
import com.Rishabh.Service.ProductServices;
import com.Rishabh.mapper.ProductMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductServices {

    private final ProductRepo productRepo;
    private final StoreRepo storeRepo;
    private final CategoryRepo categoryRepo;


    @Override
    public ProductDto createProduct(ProductDto productDto, User user) throws Exception {
        Store store = this.storeRepo.findById(productDto.getStoreId())
                .orElseThrow(() -> new Exception("Store not found"));
        Category category = this.categoryRepo.findById(productDto.getCategoryId()).orElseThrow(() ->new Exception("category not found"));
        Product product = ProductMapper.toEntity(productDto ,store , category);
        Product savedProduct = this.productRepo.save(product);
        return ProductMapper.toDto(savedProduct);
    }

    @Override
    public ProductDto updateProduct(Long id, ProductDto productDto, User user) throws Exception {
        Product product = this.productRepo.findById(id).orElseThrow(() -> new Exception("Product Not Found"));

        product.setName(productDto.getName());
        product.setDescription(productDto.getDescription());
        product.setSku(productDto.getSku());
        product.setImage(productDto.getImage());
        product.setMrp(productDto.getMrp());
        product.setSellingPrice(productDto.getSellingPrice());
        product.setBrand(productDto.getBrand());
        product.setUpdatedAt(LocalDateTime.now());

        Product savedProduct = this.productRepo.save(product);
        return ProductMapper.toDto(savedProduct);
    }

    @Override
    public void deleteProduct(Long id, User user) throws Exception {
        Product product = this.productRepo.findById(id).orElseThrow(() -> new Exception("Product Not Found"));
        this.productRepo.deleteById(product.getId());
    }

    @Override
    public List<ProductDto> getProductByStoreId(Long storeId) {
        List<Product> productList = this.productRepo.findByStoreId(storeId);
        return   productList.stream().map(ProductMapper :: toDto).collect(Collectors.toList());
    }

    @Override
    public List<ProductDto> searchByKeyword(Long storeId, String keyword) {
        List<Product> productList = this.productRepo.searchByKeyword(storeId , keyword);
        return   productList.stream().map(ProductMapper :: toDto).collect(Collectors.toList());
    }
}
