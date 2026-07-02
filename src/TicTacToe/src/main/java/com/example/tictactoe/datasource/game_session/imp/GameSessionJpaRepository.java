package com.example.tictactoe.datasource.game_session.imp;

import com.example.tictactoe.datasource.game_session.model.GameSessionEntity;
import org.springframework.data.repository.CrudRepository;

import java.util.UUID;

public interface GameSessionJpaRepository extends CrudRepository<GameSessionEntity, UUID> {
}
