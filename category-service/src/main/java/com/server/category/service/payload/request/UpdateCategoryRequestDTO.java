package com.server.category.service.payload.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor

public class UpdateCategoryRequestDTO {

    @NotNull(message = "Id is required")
    private Long id;
    @NotBlank(message = "Category name is required")
    @Size(max = 255, min = 1, message = "Category name must not exceed 255 characters")
    private String name;


    private String image;
    @NotNull(message = "Salon ID is required")
    private Long salonId;


}
