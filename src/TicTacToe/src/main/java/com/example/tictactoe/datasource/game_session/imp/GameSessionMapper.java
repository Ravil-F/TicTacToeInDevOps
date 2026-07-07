package com.example.tictactoe.datasource.game_session.imp;

import com.example.tictactoe.datasource.game_session.model.GameSessionEntity;
import com.example.tictactoe.domain.game_session.model.GameSession;

public interface GameSessionMapper {
    public GameSession toDomain(GameSessionEntity gameSessionEntity);

    public GameSessionEntity toEntity(GameSession gameSession);
}
