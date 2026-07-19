package com.example.tictactoe.domain.user.service;

import com.example.tictactoe.domain.user.imp.AuthService;
import com.example.tictactoe.domain.user.imp.UserService;
import com.example.tictactoe.domain.user.model.User;
import com.example.tictactoe.web.user.model.SingUpRequest;

import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.Optional;
import java.util.UUID;

public class AuthServiceImp implements AuthService {
    private final UserService userService;

    public AuthServiceImp(UserService userService) {
        this.userService = userService;
    }

    @Override
    public boolean registration(SingUpRequest request) {
        try {
            userService.registration(request.getLogin(), request.getPassword());
            return true;
        } catch (RuntimeException e) {
            return false;
        }
    }

    @Override
    public User credential(String credential) {
        if (credential == null || !credential.startsWith("Basic ")) {
            return null;
        }

        try {
            String stringBase64 = credential.substring(6);
            String decode = new String(Base64.getDecoder().decode(stringBase64), StandardCharsets.UTF_8);
            String[] part = decode.split(":", 2);
            if (part.length != 2) {
                return null;
            }

            String login = part[0];
            String password = part[1];

            Optional<User> optional = userService.findByLogin(login);
            if (optional.isEmpty()) {
                return null;
            }

            User user = optional.get();
            if (!userService.checkPassword(user, password))
                return null;

            return user;
        } catch (RuntimeException e) {
            throw new RuntimeException("Authorization error");
        }
    }

    @Override
    public User getUserId(UUID id) {
        return userService.getUserId(id);
    }
}