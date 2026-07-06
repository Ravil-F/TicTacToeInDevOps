package com.example.tictactoe.domain.user.imp;

import com.example.tictactoe.domain.user.model.User;

import java.util.Optional;

public interface UserService {
    User registration(String login, String password);
    Optional<User> findByLogin(String login);
    boolean checkPassword(User user, String password);
}
