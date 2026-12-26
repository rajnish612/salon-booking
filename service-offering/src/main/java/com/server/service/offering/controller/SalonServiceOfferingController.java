package com.server.service.offering.controller;

import com.server.service.offering.payload.ApiResponse;
import com.server.service.offering.payload.ServiceDTO;
import com.server.service.offering.payload.request.ServiceCreateRequestDTO;
import com.server.service.offering.payload.request.UpdateServiceRequestDTO;
import com.server.service.offering.service.impl.ServiceOfferingImpl;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/service-offering/salon")
@RequiredArgsConstructor
public class SalonServiceOfferingController {
    private final ServiceOfferingImpl serviceOffering;

    @PostMapping("/create/{saloonId}/{categoryId}")
    public ResponseEntity<ApiResponse<ServiceDTO>> createService(@PathVariable Long saloonId, @PathVariable Long categoryId, @Valid @RequestBody ServiceCreateRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(serviceOffering.createService(saloonId,categoryId, dto));
    }

    @PostMapping("/update/{serviceId}")
    public ResponseEntity<ApiResponse<ServiceDTO>> updateService(@Valid @RequestBody UpdateServiceRequestDTO dto, @PathVariable Long serviceId) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(serviceOffering.updateService(dto, serviceId));
    }
}
