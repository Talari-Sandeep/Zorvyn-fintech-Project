package com.finance.controller;

import com.finance.config.JwtUtil;
import com.finance.dao.UserDAO;
import com.finance.entity.User;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private UserDAO userDAO;

    @PostMapping("/login")
    public String login(@RequestParam String username) {
        User user = userDAO.findByEmailIgnoreCase(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return jwtUtil.generateToken(user);
    }
}