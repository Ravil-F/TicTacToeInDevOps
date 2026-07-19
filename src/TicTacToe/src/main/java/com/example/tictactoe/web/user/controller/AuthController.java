package com.example.tictactoe.web.user.controller;

import com.example.tictactoe.domain.user.imp.AuthService;
import com.example.tictactoe.domain.user.model.User;
import com.example.tictactoe.web.user.imp.WebUserMapper;
import com.example.tictactoe.web.user.model.SingUpRequest;
import com.example.tictactoe.web.user.model.WebUserModel;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/tictactoe/auth")
public class AuthController {
    private final AuthService authService;
    private final WebUserMapper mapper;

    public AuthController(AuthService authService, WebUserMapper mapper) {
        this.authService = authService;
        this.mapper = mapper;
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
    public WebUserModel login(@RequestHeader("Authorization") String authRequest) {
        User user = authService.credential(authRequest);
        if (user == null) {
            throw new IllegalArgumentException("Error: Invalid credentials");
        }
        return mapper.toWeb(user);
    }

    @GetMapping("/user/{id}")
    public WebUserModel getUser(@PathVariable UUID id) {
        User user = authService.getUserId(id);
        return mapper.toWeb(user);
    }
}