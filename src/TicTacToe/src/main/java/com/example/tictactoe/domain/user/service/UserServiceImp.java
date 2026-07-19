package com.example.tictactoe.domain.user.service;

import com.example.tictactoe.datasource.user.imp.UserRepository;
import com.example.tictactoe.domain.user.imp.UserService;
import com.example.tictactoe.domain.user.model.User;


import java.util.Optional;
import java.util.UUID;

public class UserServiceImp implements UserService {
    private final UserRepository userRepository;

    public UserServiceImp(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public User registration(String login, String password) {
        if(login.isEmpty() || password.isEmpty())
            throw new RuntimeException("Login or password is not entered");

        if(userRepository.existsByLogin(login)){
            throw new RuntimeException("There is a user with that name");
        }

        User user = new User(login, password);
        userRepository.save(user);
        return user;
    }

    @Override
    public Optional<User> findByLogin(String login) {
        return userRepository.findByLogin(login);
    }

    @Override
    public boolean checkPassword(User user, String password) {
        return user.getPassword().equals(password);
    }

    @Override
    public User getUserId(UUID id) {
        return userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found"));
    }
}
