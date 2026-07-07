package com.example.tictactoe.web.user.controller;

import com.example.tictactoe.domain.user.imp.AuthService;
import com.example.tictactoe.web.user.model.SingUpRequest;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/tictactoe/auth")
public class AuthController {
    private AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public Map<String, String> register(@RequestBody SingUpRequest request) {
        Map<String, String> res = new HashMap<>();

        if(authService.registration(request))
            res.put("message", "User registered successfully");
        else  res.put("message", "User already exists");

        return res;
    }

    @PostMapping("/login")
    public Map<String, String> login(@RequestHeader("Authorization") String authRequest) {
        UUID id = authService.credential(authRequest);
        Map<String, String> res = new HashMap<>();

        if(id != null) {
            res.put("id", id.toString());
            res.put("message", "User logged in successfully");
        }
        else {
            res.put("message", "Invalid username or password");
        }

        return res;
    }
}