package com.server.service.offering.payload;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ServiceDTO {
    private Long id;

    private String name;

    private String description;

    private int duration;

    private int price;

    private Long saloonId;

    private Long categoryId;

    private String image;
}
