package com.server.saloon.service.controller;

import com.server.saloon.service.payload.ApiResponse;
import com.server.saloon.service.payload.request.SalonCreateRequestDTO;
import com.server.saloon.service.payload.request.UpdateSalonRequestDTO;
import com.server.saloon.service.payload.response.SalonResponse;
import com.server.saloon.service.service.impl.SalonServiceImpl;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/api/salons")
@RequiredArgsConstructor
public class SalonController {
    private final SalonServiceImpl salonService;


    @PostMapping
    public ResponseEntity<ApiResponse<SalonResponse>> createSaloon(
            @Valid @RequestBody SalonCreateRequestDTO dto,
            @RequestParam Long ownerId) {

        ApiResponse<SalonResponse> response =
                salonService.createSalon(dto, ownerId);

        return ResponseEntity.status(response.getStatus())
                .body(response);
    }

    @PutMapping
    public ResponseEntity<ApiResponse<SalonResponse>> updateSaloon(
            @Valid @RequestBody UpdateSalonRequestDTO dto) {

        ApiResponse<SalonResponse> response =
                salonService.updateSalon(dto);

        return ResponseEntity.status(response.getStatus())
                .body(response);
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<SalonResponse>>> getAllSaloons() {

        ApiResponse<List<SalonResponse>> response =
                salonService.getAllSalons();

        return ResponseEntity.status(response.getStatus())
                .body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<SalonResponse>> findById(
            @PathVariable Long id) {

        ApiResponse<SalonResponse> response = salonService.findById(id);

        return ResponseEntity.status(response.getStatus())
                .body(response);
    }

    @GetMapping("/owner/{ownerId}")
    public ResponseEntity<ApiResponse<SalonResponse>> getSaloonByOwnerId(
            @PathVariable Long ownerId) {

        ApiResponse<SalonResponse> response =
                salonService.getSalonByOwnerId(ownerId);

        return ResponseEntity.status(response.getStatus())
                .body(response);
    }

    @GetMapping("/search")
    public ResponseEntity<ApiResponse<List<SalonResponse>>> searchSaloonByCity(
            @RequestParam String city) {

        ApiResponse<List<SalonResponse>> response =
                salonService.searchSalonByCity(city);

        return ResponseEntity.status(response.getStatus())
                .body(response);
    }
}
