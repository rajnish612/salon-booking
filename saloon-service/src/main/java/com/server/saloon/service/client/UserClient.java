package com.server.saloon.service.client;

import com.server.saloon.service.config.UserFeignConfig;
import com.server.saloon.service.payload.ApiResponse;
import com.server.saloon.service.payload.response.UserDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "USER-SERVICE", path = "/api/users", configuration = UserFeignConfig.class)
public interface UserClient {
    @GetMapping("/{id}")
    public ApiResponse<UserDTO> getUserById(
            @PathVariable Long id);
}
