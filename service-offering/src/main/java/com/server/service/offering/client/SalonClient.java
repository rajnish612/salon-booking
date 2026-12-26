package com.server.service.offering.client;


import com.server.service.offering.config.SalonFeignConfig;
import com.server.service.offering.payload.ApiResponse;
import com.server.service.offering.payload.SalonDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "SALON-SERVICE", path = "/api/salons", configuration = SalonFeignConfig.class)
public interface SalonClient {
    @GetMapping("/{id}")
    public ApiResponse<SalonDTO> getSalonById(
            @PathVariable Long id);
}
