package com.example.product_service.service;

import com.example.product_service.dto.CategoryRequestDto;
import com.example.product_service.dto.CategoryResponseDto;
import com.example.product_service.dto.ExtendedCategoryResponseDto;

import java.util.List;

public interface CategoryService {
    CategoryResponseDto createCategory(CategoryRequestDto categoryRequestDto);

    ExtendedCategoryResponseDto getCategoryById(String categoryId);

    List<ExtendedCategoryResponseDto> getAllCategories();

    CategoryResponseDto updateCategory(String categoryId, CategoryRequestDto categoryRequestDto);

    void deleteCategory(String categoryId);
}


