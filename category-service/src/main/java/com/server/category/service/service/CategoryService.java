package com.server.category.service.service;

import com.server.category.service.payload.ApiResponse;
import com.server.category.service.payload.request.CreateCategoryRequestDTO;
import com.server.category.service.payload.response.CategoryDTO;

import java.util.List;

public interface CategoryService {
    ApiResponse<CategoryDTO> createCategory(CreateCategoryRequestDTO category,Long salonId);

    ApiResponse<List<CategoryDTO>> getCategoriesBySalonId(Long salonId);

    ApiResponse<CategoryDTO> getCategoryById(Long categoryId);

    void deleteCategoryById(Long categoryId);

}
