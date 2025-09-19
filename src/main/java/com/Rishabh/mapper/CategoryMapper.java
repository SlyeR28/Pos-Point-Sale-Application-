package com.Rishabh.mapper;

import com.Rishabh.Entity.Category;
import com.Rishabh.Payloads.dto.CategoryDto;

public class CategoryMapper {

     public static CategoryDto toDto(Category category){
         return CategoryDto.builder()
                 .name(category.getName())
                 .storeId(category.getStore()!= null?category.getStore().getId():null)
                 .build();
     }

}
