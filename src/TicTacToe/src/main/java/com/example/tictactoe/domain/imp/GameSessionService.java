package com.example.tictactoe.domain.imp;

import com.example.tictactoe.domain.model.GameSession;

import java.util.List;
import java.util.UUID;

public interface GameSessionService {
    public GameSession createGame();

    public GameSession getGame(UUID id);

    public GameSession makeMove(UUID id, int x, int y, int value);

    public boolean validatingPlayingField(GameSession session, int x, int y);

    public GameSession makePlayerMove(GameSession session, int x, int y, int value);

    public GameSession makeComputerMove(GameSession session, int value);

    public List<GameSession> getAllGames();
}
