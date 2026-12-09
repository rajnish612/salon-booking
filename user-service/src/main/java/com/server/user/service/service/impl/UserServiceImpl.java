package com.server.user.service.service.impl;

import com.server.user.service.entity.User;
import com.server.user.service.exception.ApiException;
import com.server.user.service.payload.ApiResponse;
import com.server.user.service.payload.request.CreateUserRequestDTO;
import com.server.user.service.payload.request.UpdateUserRequestDTO;
import com.server.user.service.payload.response.UserResponse;
import com.server.user.service.repository.UserRepository;
import com.server.user.service.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;

    @Override
    public ApiResponse<UserResponse> createUser(CreateUserRequestDTO dto) {
        if (userRepository.existsByEmail(dto.getEmail())) {
            throw new ApiException("User with email " + dto.getEmail() + " already exists", HttpStatus.CONFLICT);
        }

        User newUser = User.builder()
                .name(dto.getName())
                .phone(dto.getPhone())
                .password(dto.getPassword())
                .email(dto.getEmail())
                .build();
        userRepository.save(newUser);
        return ApiResponse.<UserResponse>builder()
                .message("user created successfully")
                .data(mapToUserResponse(newUser))
                .status(HttpStatus.CREATED.value())
                .build();
    }

    @Override
    public ApiResponse<List<UserResponse>> getUsers() {
        List<UserResponse> users = userRepository.findAll()
                .stream()
                .map(this::mapToUserResponse)
                .toList();
        return ApiResponse.<List<UserResponse>>builder()
                .message("users fetched successfully")
                .data(users)
                .status(HttpStatus.OK.value())
                .build();
    }

    @Override
    public ApiResponse<UserResponse> getUserById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ApiException("User not found", HttpStatus.NOT_FOUND));
        return ApiResponse.<UserResponse>builder()
                .message("user fetched successfully")
                .data(mapToUserResponse(user))
                .status(HttpStatus.OK.value())
                .build();
    }

    @Override
    public ApiResponse<UserResponse> updateUser(UpdateUserRequestDTO dto) {
        User user = userRepository.findById(dto.getId())
                .orElseThrow(() -> new ApiException("User not found", HttpStatus.NOT_FOUND));
        user.setName(dto.getName());
        user.setPhone(dto.getPhone());
        user.setPassword(dto.getPassword());
        user.setEmail(dto.getEmail());
        userRepository.save(user);
        return ApiResponse.<UserResponse>builder()
                .message("user updated successfully")
                .data(mapToUserResponse(user))
                .status(HttpStatus.OK.value())
                .build();
    }

    @Override
    public void deleteUser(Long id) {
        if (!userRepository.existsById(id)) {
            throw new ApiException("User not found", HttpStatus.NOT_FOUND);
        }
        userRepository.deleteById(id);
    }

    public UserResponse mapToUserResponse(User user) {
        return UserResponse.builder()
                .id(user.getId())
                .name(user.getName())
                .email(user.getEmail())
                .phone(user.getPhone())
                .role(user.getRole())
                .build();
    }

}
