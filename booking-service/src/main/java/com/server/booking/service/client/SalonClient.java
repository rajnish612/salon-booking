package com.server.booking.service.client;

import com.server.booking.service.config.SalonFeignConfig;
import com.server.booking.service.config.UserFeignConfig;
import com.server.booking.service.payload.ApiResponse;
import com.server.booking.service.payload.SalonDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "SALON-SERVICE", path = "/api/salons", configuration = SalonFeignConfig.class)
public interface    SalonClient {
    @GetMapping("/{id}")
    public ApiResponse<SalonDTO> getSalonById(
            @PathVariable Long id);
}
