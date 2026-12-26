package com.server.saloon.service.service.impl;

import com.server.saloon.service.client.UserClient;
import com.server.saloon.service.entity.Salon;
import com.server.saloon.service.exception.ApiException;
import com.server.saloon.service.payload.ApiResponse;
import com.server.saloon.service.payload.request.SalonCreateRequestDTO;
import com.server.saloon.service.payload.request.UpdateSalonRequestDTO;
import com.server.saloon.service.payload.response.SalonDTO;
import com.server.saloon.service.payload.response.UserDTO;
import com.server.saloon.service.repository.SalonRepository;
import com.server.saloon.service.service.SalonService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SalonServiceImpl implements SalonService {
    private final SalonRepository salonRepository;
    private final UserClient userClient;

    @Override
    public ApiResponse<SalonDTO> createSalon(
            SalonCreateRequestDTO dto, Long ownerId) {
        ApiResponse<UserDTO> response =
                userClient.getUserById(ownerId);
        salonRepository.findByEmail(dto.getEmail())
                .ifPresent(salon -> {
                    throw new ApiException("Saloon with email " + dto.getEmail() + " already exists", HttpStatus.CONFLICT);
                });
        Salon salon = Salon.builder()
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

        Salon savedSaloon = salonRepository.save(salon);

        return ApiResponse.<SalonDTO>builder()
                .message("Saloon created successfully")
                .data(mapToResponse(savedSaloon))
                .status(HttpStatus.CREATED.value())
                .build();
    }

    @Override
    public ApiResponse<SalonDTO> updateSalon(
            UpdateSalonRequestDTO dto, Long salonId) {
        if (salonId == null) {
            throw new ApiException("Salon ID is required for update", HttpStatus.BAD_REQUEST);
        }

        Salon saloon = salonRepository.findById(salonId)
                .orElseThrow(() ->
                        new ApiException("Saloon not found", HttpStatus.NOT_FOUND));

        saloon.setName(dto.getName());

        saloon.setImages(dto.getImages());

//        saloon.setPhone(dto.getPhone());

//        saloon.setEmail(dto.getEmail());

        saloon.setOpenTime(dto.getOpenTime());

        saloon.setCloseTime(dto.getCloseTime());

        Salon updatedSaloon = salonRepository.save(saloon);

        return ApiResponse.<SalonDTO>builder()
                .message("Saloon updated successfully")
                .data(mapToResponse(updatedSaloon))
                .status(HttpStatus.OK.value())
                .build();
    }

    @Override
    public ApiResponse<List<SalonDTO>> getAllSalons() {

        List<SalonDTO> saloons = salonRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();

        return ApiResponse.<List<SalonDTO>>builder()
                .message("Saloons fetched successfully")
                .data(saloons)
                .status(HttpStatus.OK.value())
                .build();
    }

    @Override
    public ApiResponse<SalonDTO> findById(Long id) {

        Salon saloon = salonRepository.findById(id)
                .orElseThrow(() ->
                        new ApiException("Saloon not found", HttpStatus.NOT_FOUND));

        return ApiResponse.<SalonDTO>builder()
                .message("Saloon fetched successfully")
                .data(mapToResponse(saloon))
                .status(HttpStatus.OK.value())
                .build();
    }

    @Override
    public ApiResponse<SalonDTO> getSalonByOwnerId(Long ownerId) {
        ApiResponse<UserDTO> response =
                userClient.getUserById(ownerId);
        Salon saloon = salonRepository.findByOwnerId(ownerId)
                .orElseThrow(() ->
                        new ApiException("Saloon not found for this owner",
                                HttpStatus.NOT_FOUND));

        return ApiResponse.<SalonDTO>builder()
                .message("Saloon fetched successfully")
                .data(mapToResponse(saloon))
                .status(HttpStatus.OK.value())
                .build();
    }

    @Override
    public ApiResponse<List<SalonDTO>> searchSalonByCity(String city) {

        List<SalonDTO> saloons = salonRepository.searchSaloons(city)
                .stream()
                .map(this::mapToResponse)
                .toList();

        return ApiResponse.<List<SalonDTO>>builder()
                .message("Saloons fetched successfully")
                .data(saloons)
                .status(HttpStatus.OK.value())
                .build();
    }

    private SalonDTO mapToResponse(Salon saloon) {

        return SalonDTO.builder()
                .id(saloon.getId())
                .name(saloon.getName())
                .images(saloon.getImages())
                .phone(saloon.getPhone())
                .email(saloon.getEmail())
                .city(saloon.getCity())
                .address(saloon.getAddress())
                .ownerId(saloon.getOwnerId())
                .openTime(saloon.getOpenTime())
                .closeTime(saloon.getCloseTime())
                .createdAt(saloon.getCreatedAt())
                .updatedAt(saloon.getUpdatedAt())
                .build();
    }

}
