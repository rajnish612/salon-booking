package com.server.service.offering.client;

import com.server.service.offering.config.CategoryFeignConfig;
import com.server.service.offering.payload.ApiResponse;
import com.server.service.offering.payload.CategoryDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "category-service",path = "/api/categories", configuration = CategoryFeignConfig.class)
public interface CategoryClient {
    @GetMapping("/{categoryId}")
    public ApiResponse<CategoryDTO> getCategoryById(
            @PathVariable Long categoryId);
}
