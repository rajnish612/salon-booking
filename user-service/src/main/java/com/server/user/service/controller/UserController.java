package com.server.user.service.controller;

import com.server.user.service.payload.ApiResponse;
import com.server.user.service.payload.request.CreateUserRequestDTO;
import com.server.user.service.payload.request.UpdateUserRequestDTO;
import com.server.user.service.payload.response.UserDTO;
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
    public ResponseEntity<ApiResponse<UserDTO>> createUser(
            @Valid @RequestBody CreateUserRequestDTO dto) {

        ApiResponse<UserDTO> response = userService.createUser(dto);

        return ResponseEntity
                .status(response.getStatus())
                .body(response);
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<UserDTO>>> getUsers() {

        ApiResponse<List<UserDTO>> response = userService.getUsers();

        return ResponseEntity
                .status(response.getStatus())
                .body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<UserDTO>> getUserById(
            @PathVariable Long id) {

        ApiResponse<UserDTO> response = userService.getUserById(id);

        return ResponseEntity
                .status(response.getStatus())
                .body(response);
    }

    @PutMapping("/{userId}")
    public ResponseEntity<ApiResponse<UserDTO>> updateUser(
            @Valid @RequestBody UpdateUserRequestDTO dto, @PathVariable Long userId) {

        ApiResponse<UserDTO> response = userService.updateUser(dto,userId);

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
