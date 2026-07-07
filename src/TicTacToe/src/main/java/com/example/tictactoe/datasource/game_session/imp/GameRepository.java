package com.example.tictactoe.datasource.game_session.imp;

import com.example.tictactoe.domain.game_session.model.GameSession;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface GameRepository{
    GameSession save(GameSession session);
    Optional<GameSession> findById(UUID id);
    List<GameSession> findAll();
    boolean existsById(UUID id);
    void deleteById(UUID id);

}
