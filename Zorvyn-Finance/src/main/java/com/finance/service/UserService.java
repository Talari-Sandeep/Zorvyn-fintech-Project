package com.finance.service;

import com.finance.dto.UserRequestDTO;
import com.finance.dto.UserResponseDTO;

import java.util.List;

public interface UserService {

    UserResponseDTO createUser(UserRequestDTO request);

    List<UserResponseDTO> getAllUsers();
}