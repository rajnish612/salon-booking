package com.server.user.service.service;

import com.server.user.service.payload.ApiResponse;
import com.server.user.service.payload.request.CreateUserRequestDTO;
import com.server.user.service.payload.request.UpdateUserRequestDTO;
import com.server.user.service.payload.response.UserDTO;

import java.util.List;

public interface UserService {

    public ApiResponse<UserDTO> createUser(CreateUserRequestDTO dto);

    public ApiResponse<List<UserDTO>> getUsers();

    public ApiResponse<UserDTO> getUserById(Long id);

    public ApiResponse<UserDTO> updateUser(UpdateUserRequestDTO dto, Long userId);

    public void deleteUser(Long id);


}
