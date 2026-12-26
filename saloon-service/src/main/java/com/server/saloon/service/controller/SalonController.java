package com.server.saloon.service.controller;

import com.server.saloon.service.payload.ApiResponse;
import com.server.saloon.service.payload.request.SalonCreateRequestDTO;
import com.server.saloon.service.payload.request.UpdateSalonRequestDTO;
import com.server.saloon.service.payload.response.SalonDTO;
import com.server.saloon.service.service.impl.SalonServiceImpl;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/salons")
@RequiredArgsConstructor
public class SalonController {
    private final SalonServiceImpl salonService;


    @PostMapping("/{ownerId}")
    public ResponseEntity<ApiResponse<SalonDTO>> createSaloon(
            @Valid @RequestBody SalonCreateRequestDTO dto, @PathVariable Long ownerId
    ) {

        ApiResponse<SalonDTO> response =
                salonService.createSalon(dto, ownerId);

        return ResponseEntity.status(response.getStatus())
                .body(response);
    }

    @PutMapping("/update/{salonId}")
    public ResponseEntity<ApiResponse<SalonDTO>> updateSaloon(
            @Valid @RequestBody UpdateSalonRequestDTO dto,@PathVariable Long salonId) {

        ApiResponse<SalonDTO> response =
                salonService.updateSalon(dto, salonId);

        return ResponseEntity.status(response.getStatus())
                .body(response);
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<SalonDTO>>> getAllSaloons() {

        ApiResponse<List<SalonDTO>> response =
                salonService.getAllSalons();

        return ResponseEntity.status(response.getStatus())
                .body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<SalonDTO>> findById(
            @PathVariable Long id) {

        ApiResponse<SalonDTO> response = salonService.findById(id);

        return ResponseEntity.status(response.getStatus())
                .body(response);
    }

    @GetMapping("/owner/{ownerId}")
    public ResponseEntity<ApiResponse<SalonDTO>> getSaloonByOwnerId(
            @PathVariable Long ownerId) {

        ApiResponse<SalonDTO> response =
                salonService.getSalonByOwnerId(ownerId);

        return ResponseEntity.status(response.getStatus())
                .body(response);
    }

    @GetMapping("/search")
    public ResponseEntity<ApiResponse<List<SalonDTO>>> searchSaloonByCity(
            @RequestParam String city) {

        ApiResponse<List<SalonDTO>> response =
                salonService.searchSalonByCity(city);

        return ResponseEntity.status(response.getStatus())
                .body(response);
    }

}
