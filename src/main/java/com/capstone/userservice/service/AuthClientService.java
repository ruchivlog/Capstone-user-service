package com.capstone.userservice.service;

import com.capstone.userservice.dto.AuthRequestDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class AuthClientService {

    @Autowired
    private RestTemplate restTemplate;

    private final String AUTH_URL = "http://localhost:8086/auth";

    // REGISTER USER
    public String register(AuthRequestDTO request) {
        return restTemplate.postForObject(
                AUTH_URL + "/register",
                request,
                String.class
        );
    }

    // LOGIN USER
    public String login(AuthRequestDTO request) {
        return restTemplate.postForObject(
                AUTH_URL + "/login",
                request,
                String.class
        );
    }
}