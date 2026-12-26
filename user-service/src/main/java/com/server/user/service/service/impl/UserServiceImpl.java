package com.server.user.service.service.impl;

import com.server.user.service.entity.User;
import com.server.user.service.exception.ApiException;
import com.server.user.service.payload.ApiResponse;
import com.server.user.service.payload.request.CreateUserRequestDTO;
import com.server.user.service.payload.request.UpdateUserRequestDTO;
import com.server.user.service.payload.response.UserDTO;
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
    public ApiResponse<UserDTO> createUser(CreateUserRequestDTO dto) {
        if (userRepository.existsByEmail(dto.getEmail())) {
            throw new ApiException("User with email " + dto.getEmail() + " already exists", HttpStatus.CONFLICT);
        }

        User newUser = User.builder()
                .name(dto.getName())
//                .phone(dto.getPhone())
                .password(dto.getPassword())
                .email(dto.getEmail())
                .build();
        userRepository.save(newUser);
        return ApiResponse.<UserDTO>builder()
                .message("user created successfully")
                .data(mapToUserResponse(newUser))
                .status(HttpStatus.CREATED.value())
                .build();
    }

    @Override
    public ApiResponse<List<UserDTO>> getUsers() {
        List<UserDTO> users = userRepository.findAll()
                .stream()
                .map(this::mapToUserResponse)
                .toList();
        return ApiResponse.<List<UserDTO>>builder()
                .message("users fetched successfully")
                .data(users)
                .status(HttpStatus.OK.value())
                .build();
    }

    @Override
    public ApiResponse<UserDTO> getUserById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ApiException("User not found", HttpStatus.NOT_FOUND));
        return ApiResponse.<UserDTO>builder()
                .message("user fetched successfully")
                .data(mapToUserResponse(user))
                .status(HttpStatus.OK.value())
                .build();
    }

    @Override
    public ApiResponse<UserDTO> updateUser(UpdateUserRequestDTO dto, Long userId) {
        if (userId == null) {
            throw new ApiException("User ID is required for update", HttpStatus.BAD_REQUEST);
        }
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ApiException("User not found", HttpStatus.NOT_FOUND));
        user.setName(dto.getName());
        user.setPhone(dto.getPhone());
        user.setEmail(dto.getEmail());
        userRepository.save(user);
        return ApiResponse.<UserDTO>builder()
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

    public UserDTO mapToUserResponse(User user) {
        return UserDTO.builder()
                .id(user.getId())
                .name(user.getName())
                .email(user.getEmail())
                .phone(user.getPhone())
                .role(user.getRole())
                .build();
    }

}
