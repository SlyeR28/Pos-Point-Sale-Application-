package com.Rishabh.Service;

import com.Rishabh.Payloads.dto.CategoryDto;
import com.Rishabh.exception.UserException;

import java.util.List;

public interface CategoryService{
    CategoryDto createCategory(CategoryDto categoryDto) throws UserException;
    List<CategoryDto> getCategoriesByStore(Long storeId);
    CategoryDto updateCategory(Long id , CategoryDto categoryDto) throws UserException;
    void deleteCategory(Long id) throws UserException;

}
