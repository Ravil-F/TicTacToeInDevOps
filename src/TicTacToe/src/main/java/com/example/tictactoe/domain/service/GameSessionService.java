package com.example.tictactoe.domain.service;

import com.example.tictactoe.datasource.repository.GameRepository;
import com.example.tictactoe.domain.enum_type.GameStatus;
import com.example.tictactoe.domain.enum_type.Player;
import com.example.tictactoe.domain.model.Board;
import com.example.tictactoe.domain.model.GameSession;
import com.example.tictactoe.domain.model.TicTacRules;
import org.springframework.stereotype.Service;

import java.util.UUID;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class GameSessionService{
    private final GameRepository gameRepository;
    private final TicTacRules rules;

    public GameSessionService(GameRepository gameRepository,
                              TicTacRules rules) {
        this.gameRepository = gameRepository;
        this.rules = rules;
    }

    public GameSession createGame(UUID playerId, String mode) {
        Board board = new Board(3);
        GameSession newGame = new GameSession(board);
        newGame.setPlayerX(playerId);

       newGame.setStatus(GameStatus.WAITING);
       newGame.setCurrentPlayer(Player.X);

        return gameRepository.save(newGame);
    }

    public GameSession addingSecondPlayer(UUID gameID, UUID playerID){
        GameSession gameSession = gameRepository.findById(gameID)
                .orElseThrow(()->new RuntimeException("Game not foud"));

        if(gameSession.getStatus() != GameStatus.WAITING)
            throw new IllegalArgumentException("Game is not waiting for players");

        gameSession.setPlayerO(playerID);
        gameSession.setStatus(GameStatus.IN_PROGRESS);
        gameSession.setCurrentPlayer(Player.X);
        return gameRepository.save(gameSession);
    }

    public GameSession getGame(UUID id) {
        return gameRepository.findById(id).orElseThrow(() -> new RuntimeException("Error: game not found"));
    }

    public List<GameSession> getAllGames() {
        return gameRepository.findAll();
    }

    public List<GameSession> getAvailableGame(){
        return gameRepository.findAll().stream().
                filter(game -> game.getStatus() == GameStatus.WAITING)
                .collect(Collectors.toList());
    }

    public GameSession makeMove(UUID id, int x, int y, int value, UUID userID) {
        GameSession session = gameRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Error: game not found"));

        if(session.getStatus() != GameStatus.IN_PROGRESS)
            throw new IllegalArgumentException("GameOver. The player winner: " + session.getStatus());

        if (session.getCurrentPlayer() == Player.X) {
            if (!userID.equals(session.getPlayerX()))
                throw new IllegalArgumentException("Error: not player X.");
            if (value != 1)
                throw new IllegalArgumentException("Error: the value of player X = 1");
        }

        if (session.getCurrentPlayer() == Player.O && session.getPlayerO() != null) {
            if (!userID.equals(session.getPlayerO()))
                throw new IllegalArgumentException("Error: not player 0.");
            if (value != -1)
                throw new IllegalArgumentException("Error: the value of player 0 = -1");
        }

        if(session.getCurrentPlayer() == Player.X) {
            session = makePlayerMove(session, x, y, value);
            if (session.getStatus() == GameStatus.IN_PROGRESS) {
                session.setCurrentPlayer(Player.O);
                if(session.getPlayerO() != null)
                    return gameRepository.save(session);
            }
        }

        if(session.getStatus() == GameStatus.IN_PROGRESS && session.getCurrentPlayer() == Player.O){
            session = makePlayerMove(session, x, y, value);
            session.setCurrentPlayer(Player.X);
        }

        return gameRepository.save(session);
    }

    public boolean validatingPlayingField(GameSession session, int x, int y) {
        return session.getBoard().takeValue(x, y) == 0;
    }

    public GameSession makePlayerMove(GameSession session, int x, int y, int value) {
        if (!validatingPlayingField(session, x, y))
            throw new IllegalArgumentException("Error: cell is not empty.");

        session.getBoard().putValue(x, y, value);

        if (rules.isDraw(session.getBoard()))
            session.setStatus(GameStatus.DRAW);
        else if (rules.isWinner(session.getBoard(), value)) {
            if(value == 1) session.setStatus(GameStatus.X_WON);
            else session.setStatus(GameStatus.O_WON);
        }

        return session;
    }
}
