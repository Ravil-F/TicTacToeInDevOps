package com.example.tictactoe.datasource.user.repository;

import com.example.tictactoe.datasource.user.imp.UserJpaRepository;
import com.example.tictactoe.datasource.user.imp.UserMapper;
import com.example.tictactoe.datasource.user.imp.UserRepository;
import com.example.tictactoe.datasource.user.model.UserEntity;
import com.example.tictactoe.domain.user.model.User;

import java.util.Optional;
import java.util.UUID;

public class UserRepositoryImp implements UserRepository {

    private final UserJpaRepository userJpaRepository;
    private final UserMapper mapper;

    public UserRepositoryImp(UserJpaRepository userJpaRepository, UserMapper mapper) {
        this.userJpaRepository = userJpaRepository;
        this.mapper = mapper;
    }

    @Override
    public User save(User user) {
        UserEntity userEntity = mapper.toEntity(user);
        UserEntity userEntitySaved = userJpaRepository.save(userEntity);
        return mapper.toDomain(userEntitySaved);
    }

    @Override
    public Optional<User> findById(UUID id) {
        return userJpaRepository.findById(id).map(mapper::toDomain);
    }

    @Override
    public Optional<User> findByLogin(String login) {
        return userJpaRepository.findByLogin(login).map(mapper::toDomain);
    }

    @Override
    public boolean existsByLogin(String login) {
        return userJpaRepository.existsByLogin(login);
    }
}
