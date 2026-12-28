package com.server.booking.service.client;

import com.server.booking.service.config.ServiceOfferingFeignConfig;
import com.server.booking.service.payload.ApiResponse;
import com.server.booking.service.payload.ServiceDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.Set;

@FeignClient(name = "SERVICE-OFFERING", path = "/api/service-offering",configuration = ServiceOfferingFeignConfig.class)
public interface ServiceOfferingClient {
    @GetMapping
    public ApiResponse<List<ServiceDTO>> getServiceByIds(@RequestParam Set<Long> ids);
}
