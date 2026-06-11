package com.example.tictactoe.datasource.imp;

import com.example.tictactoe.domain.model.GameSession;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface GameRepository {
    public GameSession save(GameSession session);

    public void deleteById(UUID id);

    public Optional<GameSession> findById(UUID id);

    public boolean existById(UUID id);

    public List<GameSession> findAll();
}
