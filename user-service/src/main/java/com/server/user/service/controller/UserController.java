package com.server.user.service.controller;

import com.server.user.service.payload.ApiResponse;
import com.server.user.service.payload.request.CreateUserRequestDTO;
import com.server.user.service.payload.request.UpdateUserRequestDTO;
import com.server.user.service.payload.response.UserResponse;
import com.server.user.service.service.UserService;
import com.server.user.service.service.impl.UserServiceImpl;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {
    private final UserServiceImpl userService;

    @PostMapping
    public ResponseEntity<ApiResponse<UserResponse>> createUser(
            @Valid @RequestBody CreateUserRequestDTO dto) {

        ApiResponse<UserResponse> response = userService.createUser(dto);

        return ResponseEntity
                .status(response.getStatus())
                .body(response);
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<UserResponse>>> getUsers() {

        ApiResponse<List<UserResponse>> response = userService.getUsers();

        return ResponseEntity
                .status(response.getStatus())
                .body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<UserResponse>> getUserById(
            @PathVariable Long id) {

        ApiResponse<UserResponse> response = userService.getUserById(id);

        return ResponseEntity
                .status(response.getStatus())
                .body(response);
    }

    @PutMapping
    public ResponseEntity<ApiResponse<UserResponse>> updateUser(
            @Valid @RequestBody UpdateUserRequestDTO dto) {

        ApiResponse<UserResponse> response = userService.updateUser(dto);

        return ResponseEntity
                .status(response.getStatus())
                .body(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {

        userService.deleteUser(id);

        return ResponseEntity.noContent()
                .build();
    }
}
