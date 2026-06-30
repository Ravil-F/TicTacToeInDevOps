package com.example.tictactoe.datasource.gamesession.imp;

import com.example.tictactoe.datasource.gamesession.model.GameSessionEntity;
import com.example.tictactoe.domain.model.GameSession;

public interface GameSessionMapper {
    public GameSession toDomain(GameSessionEntity gameSessionEntity);

    public GameSessionEntity toEntity(GameSession gameSession);
}
