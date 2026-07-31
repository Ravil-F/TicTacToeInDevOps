package com.example.tictactoe.domain.game_session.imp;

import com.example.tictactoe.domain.game_session.model.GameSession;

import java.util.List;
import java.util.UUID;

public interface GameSessionService {
    public GameSession createGame(UUID playerId, String mode);

    public GameSession addingSecondPlayer(UUID gameID, UUID playerID);

    public GameSession getGame(UUID id);

    public GameSession makeMove(UUID id, int x, int y, int value, UUID userID);

    public boolean validatingPlayingField(GameSession session, int x, int y);

    public GameSession makePlayerMove(GameSession session, int x, int y, int value);

    public GameSession makeComputerMove(GameSession session, int value);

    public List<GameSession> getAllGames();

    public List<GameSession> getAvailableGame();
}
