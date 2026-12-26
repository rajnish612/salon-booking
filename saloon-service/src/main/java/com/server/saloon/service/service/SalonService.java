package com.server.saloon.service.service;

import com.server.saloon.service.payload.ApiResponse;
import com.server.saloon.service.payload.request.SalonCreateRequestDTO;
import com.server.saloon.service.payload.request.UpdateSalonRequestDTO;
import com.server.saloon.service.payload.response.SalonDTO;

import java.util.List;

public interface SalonService {
    ApiResponse<SalonDTO> createSalon(SalonCreateRequestDTO dto, Long ownerId);

    ApiResponse<SalonDTO> updateSalon(UpdateSalonRequestDTO dto,Long salonId);

    ApiResponse<List<SalonDTO>> getAllSalons();


    ApiResponse<SalonDTO> findById(Long id);

    ApiResponse<SalonDTO> getSalonByOwnerId(Long ownerId);

    ApiResponse<List<SalonDTO>> searchSalonByCity(String city);
}
