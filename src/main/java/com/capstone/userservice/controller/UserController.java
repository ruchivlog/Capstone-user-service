package com.capstone.userservice.controller;

import com.capstone.userservice.dto.JwtResponse;
import com.capstone.userservice.dto.LoginRequest;
import com.capstone.userservice.entity.User;
import com.capstone.userservice.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;

    // REGISTER
    @PostMapping("/register")
    public User registerUser(@RequestBody User user) {
        return userService.registerUser(user);
    }

    // LOGIN (RETURN JWT)
    @PostMapping("/login")
    public JwtResponse login(@RequestBody LoginRequest request) {
        return userService.loginUser(
                request.getEmail(),
                request.getPassword()
        );
    }
}