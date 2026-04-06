package com.finance.controller;

import com.finance.dto.UserRequestDTO;
import com.finance.dto.UserResponseDTO;
import com.finance.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService service;

    @PostMapping
    public UserResponseDTO createUser(@RequestBody UserRequestDTO request) {
        return service.createUser(request);
    }

    @GetMapping
    public List<UserResponseDTO> getAllUsers() {
        return service.getAllUsers();
    }
}