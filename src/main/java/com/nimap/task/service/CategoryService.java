package com.nimap.task.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.nimap.task.entity.Category;

import java.util.Optional;

public interface CategoryService {

    Category createCategory(Category category);

    Page<Category> getAllCategories(Pageable pageable);

    Optional<Category> getCategoryById(Long id);

    Category updateCategory(Long id, Category updatedCategory);

    void deleteCategory(Long id);
    
    
    
    
}