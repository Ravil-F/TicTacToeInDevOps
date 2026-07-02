package com.example.tictactoe.datasource.user.imp;

import com.example.tictactoe.datasource.user.model.UserEntity;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

public interface UserJpaRepository extends CrudRepository<UserEntity, UUID> {
    Optional<UserEntity> findByLogin(String login);
    boolean existsByLogin(String login);
}
