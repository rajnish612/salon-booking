package com.server.booking.service.client;

import com.server.booking.service.config.UserFeignConfig;
import com.server.booking.service.payload.ApiResponse;
import com.server.booking.service.payload.UserDTO;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "USER-SERVICE", path = "/api/users", configuration = UserFeignConfig.class)
public interface UserClient {
    @GetMapping("/{id}")
    public ApiResponse<UserDTO> getUserById(
            @PathVariable Long id);
}
