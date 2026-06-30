package com.example.tictactoe.datasource.gamesession.imp;

import com.example.tictactoe.datasource.gamesession.model.GameSessionEntity;
import org.springframework.data.repository.CrudRepository;

import java.util.UUID;

public interface GameSessionJpaRepository extends CrudRepository<GameSessionEntity, UUID> {
}
