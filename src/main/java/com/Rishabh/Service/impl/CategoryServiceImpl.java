package com.Rishabh.Service.impl;

import com.Rishabh.Entity.Category;
import com.Rishabh.Entity.Store;
import com.Rishabh.Entity.User;
import com.Rishabh.Payloads.dto.CategoryDto;
import com.Rishabh.Repository.CategoryRepo;
import com.Rishabh.Repository.StoreRepo;
import com.Rishabh.Service.CategoryService;
import com.Rishabh.Service.UserService;
import com.Rishabh.domain.UserRole;
import com.Rishabh.exception.UserException;
import com.Rishabh.mapper.CategoryMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepo categoryRepo;
    private final UserService userService;
    private final StoreRepo storeRepo;

    @Override
    public CategoryDto createCategory(CategoryDto categoryDto) throws UserException {
        User user = this.userService.getCurrentUser();
        Store store = this.storeRepo.findById(categoryDto.getStoreId()).orElseThrow(() ->
                new UserException("Store not found"));
        Category category = Category.builder()
                .store(store)
                .name(categoryDto.getName())
                .build();
        return CategoryMapper.toDto(category);
    }

    @Override
    public List<CategoryDto> getCategoriesByStore(Long storeId) {
        List<Category> categories = this.categoryRepo.findByStoreId(storeId);
        return categories.stream().map(CategoryMapper::toDto).collect(Collectors.toList());
    }

    @Override
    public CategoryDto updateCategory( Long id ,CategoryDto categoryDto) throws UserException {
       Category category = this.categoryRepo.findById(categoryDto.getId()).orElseThrow(() -> new UserException("id not found "));
       User user = userService.getCurrentUser();
       category.setName(categoryDto.getName());
       return CategoryMapper.toDto(categoryRepo.save(category));
    }

    @Override
    public void deleteCategory(Long id) throws UserException {
        Category category = this.categoryRepo.findById(id).orElseThrow(() -> new UserException("id not found "));
        User user = userService.getCurrentUser();
        this.categoryRepo.deleteById(id);
    }

    private void checkAuthority(User user , Store store) throws Exception {
        boolean isAdmin = user.getRole().equals(UserRole.ROLE_STORE_ADMIN);
        boolean isManager = user.getRole().equals(UserRole.ROLE_STORE_MANAGER);
        boolean isSameStore = user.equals(store.getStoreAdmin());

        if(!(isAdmin && isSameStore) && !isManager){
            throw new Exception("you don't have access  to manage this category");
        }

    }
}
