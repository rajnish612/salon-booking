package com.server.category.service.payload.response;

import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class CategoryDTO {
    private Long id;
    private String name;


    private String image;

    private Long salonId;
}
