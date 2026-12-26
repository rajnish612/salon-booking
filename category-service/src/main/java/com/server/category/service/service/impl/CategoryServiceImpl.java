package com.server.category.service.service.impl;

import com.server.category.service.client.SalonClient;
import com.server.category.service.entity.Category;
import com.server.category.service.exception.ApiException;
import com.server.category.service.payload.ApiResponse;
import com.server.category.service.payload.request.CreateCategoryRequestDTO;
import com.server.category.service.payload.response.CategoryDTO;
import com.server.category.service.repository.CategoryRepository;
import com.server.category.service.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {
    private final CategoryRepository categoryRepository;
    private final SalonClient salonClient;

    @Override
    public ApiResponse<CategoryDTO> createCategory(CreateCategoryRequestDTO dto, Long salonId) {
        if (salonId == null) {
            throw new ApiException("Salon ID is required for creating a category", HttpStatus.BAD_REQUEST);
        }
        salonClient.getSalonById(salonId); // Verify that the salon exists

        Category newCategory = Category.builder()
                .name(dto.getName())
                .salonId(salonId)
                .image(dto.getImage())
                .build();
        categoryRepository.save(newCategory);

        return ApiResponse.

                <CategoryDTO>builder()
                .

                message("Category created successfully")
                        .

                data(mapToCategoryResponse(newCategory))
                        .

                status(HttpStatus.CREATED.value())
                        .

                build();

    }

    @Override
    public ApiResponse<List<CategoryDTO>> getCategoriesBySalonId(Long salonId) {
        salonClient.getSalonById(salonId); // Verify that the salon exists
        return ApiResponse.<List<CategoryDTO>>builder()
                .data(
                        categoryRepository.findBySalonId(salonId)
                                .stream()
                                .map(this::mapToCategoryResponse)
                                .toList()
                )
                .message("Categories retrieved successfully")
                .status(HttpStatus.OK.value())
                .build();

    }

    @Override
    public ApiResponse<CategoryDTO> getCategoryById(Long categoryId) {
        return ApiResponse.<CategoryDTO>builder()
                .data(
                        categoryRepository.findById(categoryId)
                                .map(this::mapToCategoryResponse)
                                .orElseThrow(() -> new ApiException("Category not found", HttpStatus.NOT_FOUND))
                )
                .message("Categories retrieved successfully")
                .status(HttpStatus.OK.value())
                .build();
    }

    @Override
    public void deleteCategoryById(Long categoryId) {
        if (!categoryRepository.existsById(categoryId)) {
            throw new ApiException("Category not found", HttpStatus.NOT_FOUND);
        }
        categoryRepository.deleteById(categoryId);

    }

    private CategoryDTO mapToCategoryResponse(Category category) {
        return CategoryDTO.builder()
                .id(category.getId())
                .name(category.getName())
                .image(category.getImage())
                .salonId(category.getSalonId())
                .build();
    }
}
