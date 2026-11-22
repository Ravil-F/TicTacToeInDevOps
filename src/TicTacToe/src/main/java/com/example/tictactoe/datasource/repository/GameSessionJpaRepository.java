package com.example.tictactoe.datasource.repository;

import com.example.tictactoe.datasource.model.GameSessionEntity;
import org.springframework.data.repository.CrudRepository;

import java.util.UUID;

public interface GameSessionJpaRepository extends CrudRepository<GameSessionEntity, UUID> {
}
