package com.server.category.service.controller;

import com.server.category.service.payload.ApiResponse;
import com.server.category.service.payload.request.CreateCategoryRequestDTO;
import com.server.category.service.payload.response.CategoryDTO;
import com.server.category.service.service.impl.CategoryServiceImpl;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/api/categories")
@RestController
@RequiredArgsConstructor
public class CategoryController {
    private final CategoryServiceImpl categoryService;

    @PostMapping("/{salonId}")
    public ResponseEntity<ApiResponse<CategoryDTO>> createCategory(
           @Valid @RequestBody CreateCategoryRequestDTO dto ,@PathVariable Long salonId) {
        ApiResponse<CategoryDTO> response = categoryService.createCategory(dto,salonId);
        return ResponseEntity.status(response.getStatus())
                .body(response);
    }

    @GetMapping("/salon/{salonId}")
    public ResponseEntity<ApiResponse<List<CategoryDTO>>> getCategoriesBySalonId(
            @PathVariable Long salonId) {
        ApiResponse<List<CategoryDTO>> response =
                categoryService.getCategoriesBySalonId(salonId);
        return ResponseEntity.status(response.getStatus())
                .body(response);
    }

    @GetMapping("/{categoryId}")
    public ResponseEntity<ApiResponse<CategoryDTO>> getCategoryById(
            @PathVariable Long categoryId) {
        ApiResponse<CategoryDTO> response =
                categoryService.getCategoryById(categoryId);
        return ResponseEntity.status(response.getStatus())
                .body(response);
    }

    @DeleteMapping("/{categoryId}")
    public ResponseEntity<Void> deleteCategoryById(
            @PathVariable Long categoryId) {
        categoryService.deleteCategoryById(categoryId);
        return ResponseEntity.noContent()
                .build();
    }
}
