package com.server.service.offering.controller;

import com.server.service.offering.payload.ApiResponse;
import com.server.service.offering.payload.ServiceDTO;
import com.server.service.offering.service.impl.ServiceOfferingImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Set;

@RestController
@RequestMapping("/api/service-offering")
@RequiredArgsConstructor
public class ServiceOfferingController {
    private final ServiceOfferingImpl serviceOffering;

    @GetMapping("/all/{salonId}")
    public ResponseEntity<ApiResponse<List<ServiceDTO>>> getServicesBySalonIdAndCategoryId(@PathVariable Long salonId, @RequestParam(required = false) Long categoryId) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(serviceOffering.getAllServicesBySalonIdAndCategoryId(salonId, categoryId));
    }


    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ServiceDTO>> getServiceById(@PathVariable Long id) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(serviceOffering.getServiceById(id));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<ServiceDTO>>> getServicesByIds(@RequestParam Set<Long> ids) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(serviceOffering.getServiceByIds(ids));
    }
}
