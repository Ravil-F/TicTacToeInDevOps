package com.example.tictactoe.datasource.imp;

import com.example.tictactoe.datasource.model.GameSessionEntity;
import com.example.tictactoe.domain.model.GameSession;

public interface DsMapper {
    public GameSession toDomain(GameSessionEntity gameSessionEntity);

    public GameSessionEntity toEntity(GameSession gameSession);
}
