package com.example.tictactoe.domain.imp;

import com.example.tictactoe.domain.model.User;

import java.util.Optional;

public interface UserService {
    User registration(String login, String password);
    Optional<User> findByLogin(String login);
    boolean checkPassword(User user, String password);
}
