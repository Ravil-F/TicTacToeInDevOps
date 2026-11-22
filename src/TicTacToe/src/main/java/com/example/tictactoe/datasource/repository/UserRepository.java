package com.example.tictactoe.datasource.repository;

import com.example.tictactoe.datasource.mapper.UserMapper;
import com.example.tictactoe.datasource.model.UserEntity;
import com.example.tictactoe.domain.model.User;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.UUID;

@Component
public class UserRepository{

    private final UserJpaRepository userJpaRepository;
    private final UserMapper mapper;

    public UserRepository(UserJpaRepository userJpaRepository, UserMapper mapper) {
        this.userJpaRepository = userJpaRepository;
        this.mapper = mapper;
    }

    public User save(User user) {
        UserEntity userEntity = mapper.toEntity(user);
        UserEntity userEntitySaved = userJpaRepository.save(userEntity);
        return mapper.toDomain(userEntitySaved);
    }

    public Optional<User> findById(UUID id) {
        return userJpaRepository.findById(id).map(mapper::toDomain);
    }

    public Optional<User> findByLogin(String login) {
        return userJpaRepository.findByLogin(login).map(mapper::toDomain);
    }

    public boolean existsByLogin(String login) {
        return userJpaRepository.existsByLogin(login);
    }
}
