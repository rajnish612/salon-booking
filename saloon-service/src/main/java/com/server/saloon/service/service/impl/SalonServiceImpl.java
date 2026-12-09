package com.server.saloon.service.service.impl;

import com.server.saloon.service.entity.Salon;
import com.server.saloon.service.exception.ApiException;
import com.server.saloon.service.payload.ApiResponse;
import com.server.saloon.service.payload.request.SalonCreateRequestDTO;
import com.server.saloon.service.payload.request.UpdateSalonRequestDTO;
import com.server.saloon.service.payload.response.SalonResponse;
import com.server.saloon.service.repository.SaloonRepository;
import com.server.saloon.service.service.SalonService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SalonServiceImpl implements SalonService {
    private final SaloonRepository saloonRepository;

    @Override
    public ApiResponse<SalonResponse> createSalon(
            SalonCreateRequestDTO dto, Long ownerId) {

        Salon saloon = Salon.builder()
                .name(dto.getName())
                .images(dto.getImages())
                .phone(dto.getPhone())
                .email(dto.getEmail())
                .ownerId(ownerId)
                .address(dto.getAddress())
                .city(dto.getCity())
                .openTime(dto.getOpenTime())
                .closeTime(dto.getCloseTime())
                .build();

        Salon savedSaloon = saloonRepository.save(saloon);

        return ApiResponse.<SalonResponse>builder()
                .message("Saloon created successfully")
                .data(mapToResponse(savedSaloon))
                .status(HttpStatus.CREATED.value())
                .build();
    }

    @Override
    public ApiResponse<SalonResponse> updateSalon(
            UpdateSalonRequestDTO dto) {

        Salon saloon = saloonRepository.findById(dto.getId())
                .orElseThrow(() ->
                        new ApiException("Saloon not found", HttpStatus.NOT_FOUND));

        saloon.setName(dto.getName());

        saloon.setImages(dto.getImages());

        saloon.setPhone(dto.getPhone());

        saloon.setEmail(dto.getEmail());

        saloon.setOpenTime(dto.getOpenTime());

        saloon.setCloseTime(dto.getCloseTime());

        Salon updatedSaloon = saloonRepository.save(saloon);

        return ApiResponse.<SalonResponse>builder()
                .message("Saloon updated successfully")
                .data(mapToResponse(updatedSaloon))
                .status(HttpStatus.OK.value())
                .build();
    }

    @Override
    public ApiResponse<List<SalonResponse>> getAllSalons() {

        List<SalonResponse> saloons = saloonRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();

        return ApiResponse.<List<SalonResponse>>builder()
                .message("Saloons fetched successfully")
                .data(saloons)
                .status(HttpStatus.OK.value())
                .build();
    }

    @Override
    public ApiResponse<SalonResponse> findById(Long id) {

        Salon saloon = saloonRepository.findById(id)
                .orElseThrow(() ->
                        new ApiException("Saloon not found", HttpStatus.NOT_FOUND));

        return ApiResponse.<SalonResponse>builder()
                .message("Saloon fetched successfully")
                .data(mapToResponse(saloon))
                .status(HttpStatus.OK.value())
                .build();
    }

    @Override
    public ApiResponse<SalonResponse> getSalonByOwnerId(Long ownerId) {

        Salon saloon = saloonRepository.findByOwnerId(ownerId)
                .orElseThrow(() ->
                        new ApiException("Saloon not found for this owner",
                                HttpStatus.NOT_FOUND));

        return ApiResponse.<SalonResponse>builder()
                .message("Saloon fetched successfully")
                .data(mapToResponse(saloon))
                .status(HttpStatus.OK.value())
                .build();
    }

    @Override
    public ApiResponse<List<SalonResponse>> searchSalonByCity(String city) {

        List<SalonResponse> saloons = saloonRepository.searchSaloons(city)
                .stream()
                .map(this::mapToResponse)
                .toList();

        return ApiResponse.<List<SalonResponse>>builder()
                .message("Saloons fetched successfully")
                .data(saloons)
                .status(HttpStatus.OK.value())
                .build();
    }

    private SalonResponse mapToResponse(Salon saloon) {

        return SalonResponse.builder()
                .id(saloon.getId())
                .name(saloon.getName())
                .images(saloon.getImages())
                .phone(saloon.getPhone())
                .email(saloon.getEmail())
                .city(saloon.getCity())
                .city(saloon.getAddress())
                .ownerId(saloon.getOwnerId())
                .openTime(saloon.getOpenTime())
                .closeTime(saloon.getCloseTime())
                .createdAt(saloon.getCreatedAt())
                .updatedAt(saloon.getUpdatedAt())
                .build();
    }
}
