package com.example.tictactoe.datasource.user.imp;

import com.example.tictactoe.domain.user.model.User;

import java.util.Optional;
import java.util.UUID;

public interface UserRepository {
    User save(User user);
    Optional<User> findById(UUID id);
    Optional<User> findByLogin(String login);
    boolean existsByLogin(String login);
}
