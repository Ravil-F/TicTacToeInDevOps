package com.example.tictactoe.domain.service;

import com.example.tictactoe.datasource.repository.UserRepository;
import com.example.tictactoe.domain.model.User;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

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

    public Optional<User> findByLogin(String login) {
        return userRepository.findByLogin(login);
    }

    public boolean checkPassword(User user, String password) {
        return user.getPassword().equals(password);
    }

    public User getUserId(UUID id) {
        return userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found"));
    }
}
