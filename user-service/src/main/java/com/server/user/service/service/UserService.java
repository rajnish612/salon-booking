package com.server.user.service.service;

import com.server.user.service.payload.ApiResponse;
import com.server.user.service.payload.request.CreateUserRequestDTO;
import com.server.user.service.payload.request.UpdateUserRequestDTO;
import com.server.user.service.payload.response.UserResponse;

import java.util.List;

public interface UserService {

    public ApiResponse<UserResponse> createUser(CreateUserRequestDTO dto);

    public ApiResponse<List<UserResponse>> getUsers();

    public ApiResponse<UserResponse> getUserById(Long id);

    public ApiResponse<UserResponse> updateUser(UpdateUserRequestDTO dto);

    public void deleteUser(Long id);


}
