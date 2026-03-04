package com.codewithAakash.services;

import com.codewithAakash.playload.CategoryDto;
import java.util.List;

public interface CategoryService {

    // Create a new category
    CategoryDto createCategory(CategoryDto categoryDto);

    // Update existing category by ID
    CategoryDto updateCategory(CategoryDto categoryDto, Integer categoryId);

    // Get category by ID
    CategoryDto getCategoryById(Integer categoryId);

    // Get list of all categories
    List<CategoryDto> getAllCategories();

    // Delete category by ID
    void deleteCategory(Integer categoryId);
}