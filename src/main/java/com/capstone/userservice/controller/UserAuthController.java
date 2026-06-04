package com.capstone.userservice.controller;

import com.capstone.userservice.dto.AuthRequestDTO;
import com.capstone.userservice.service.AuthClientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users/auth")
public class UserAuthController {

    @Autowired
    private AuthClientService authClientService;

    // REGISTER via USER SERVICE
    @PostMapping("/register")
    public String register(@RequestBody AuthRequestDTO request) {
        return authClientService.register(request);
    }

    // LOGIN via USER SERVICE
    @PostMapping("/login")
    public String login(@RequestBody AuthRequestDTO request) {
        return authClientService.login(request);
    }
}