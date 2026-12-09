package com.server.saloon.service.service;

import com.server.saloon.service.payload.ApiResponse;
import com.server.saloon.service.payload.request.SalonCreateRequestDTO;
import com.server.saloon.service.payload.request.UpdateSalonRequestDTO;
import com.server.saloon.service.payload.response.SalonResponse;

import java.util.List;

public interface SalonService {
    ApiResponse<SalonResponse> createSalon(SalonCreateRequestDTO dto, Long ownerId);

    ApiResponse<SalonResponse> updateSalon(UpdateSalonRequestDTO dto);

    ApiResponse<List<SalonResponse>> getAllSalons();


    ApiResponse<SalonResponse> findById(Long id);

    ApiResponse<SalonResponse> getSalonByOwnerId(Long ownerId);

    ApiResponse<List<SalonResponse>> searchSalonByCity(String city);
}
