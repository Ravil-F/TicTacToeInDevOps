package com.example.tictactoe.domain.game_session.service;

import com.example.tictactoe.datasource.game_session.imp.GameRepository;
import com.example.tictactoe.domain.algorithm.MinMaxAlgorithm;
import com.example.tictactoe.domain.game_session.enum_type.GameStatus;
import com.example.tictactoe.domain.game_session.enum_type.Player;
import com.example.tictactoe.domain.game_session.imp.GameRules;
import com.example.tictactoe.domain.game_session.imp.GameSessionService;
import com.example.tictactoe.domain.game_session.model.Board;
import com.example.tictactoe.domain.game_session.model.GameSession;
import com.example.tictactoe.utils.CommonProperties;


import java.util.Arrays;
import java.util.UUID;
import java.util.List;
import java.util.stream.Collectors;

public class GameSessionServiceImp implements GameSessionService {
    private final GameRepository gameRepository;
    private final CommonProperties commonProperties;
    private final GameRules rules;
    private final MinMaxAlgorithm minMax;

    public GameSessionServiceImp(GameRepository gameRepository,
                                 GameRules rules,
                                 MinMaxAlgorithm minMax,
                                 CommonProperties commonProperties) {
        this.gameRepository = gameRepository;
        this.commonProperties = commonProperties;
        this.rules = rules;
        this.minMax = minMax;
    }

    @Override
    public GameSession createGame(UUID playerId, String mode) {
        Board board = new Board(commonProperties.getSize());
        GameSession newGame = new GameSession(board);
        newGame.setPlayerX(playerId);

        if("pk".equalsIgnoreCase(mode)){
            newGame.setPlayerO(null);
            newGame.setStatus(GameStatus.IN_PROGRESS);
            newGame.setCurrentPlayer(Player.X);
        }else{
            newGame.setStatus(GameStatus.WAITING);
            newGame.setCurrentPlayer(Player.X);
        }

        return gameRepository.save(newGame);
    }

    @Override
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

    @Override
    public GameSession getGame(UUID id) {
        return gameRepository.findById(id).orElseThrow(() -> new RuntimeException("Error: game not found"));
    }

    @Override
    public List<GameSession> getAllGames() {
        return gameRepository.findAll();
    }

    @Override
    public List<GameSession> getAvailableGame(){
        return gameRepository.findAll().stream().
                filter(game -> game.getStatus() == GameStatus.WAITING)
                .collect(Collectors.toList());
    }

    @Override
    public GameSession makeMove(UUID id, int x, int y, int value, UUID userID) {
        GameSession session = gameRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Error: game not found"));

        if(session.getStatus() != GameStatus.IN_PROGRESS)
            throw new IllegalArgumentException("GameOver. The player winner: " + session.getStatus());

//        UUID tmpId = gameRepository.findById();


        //добавить проверку на то, что Х игрок = Id
        if (session.getCurrentPlayer() == Player.X) {
            if (!userID.equals(session.getPlayerX()))
                throw new IllegalArgumentException("Error: not player X.");
            if (value != 1)
                throw new IllegalArgumentException("Error: the value of player X = 1");
        }

        if (session.getCurrentPlayer() == Player.O) {
            if (!userID.equals(session.getPlayerO()) && session.getPlayerO() != null)
                throw new IllegalArgumentException("Error: not player 0.");
            if (value != -1)
                throw new IllegalArgumentException("Error: the value of player 0 = -1");
        }

        if(session.getCurrentPlayer() == Player.X) {
            session = makePlayerMove(session, x, y, value);
            if (session.getStatus() == GameStatus.IN_PROGRESS) {
                session.setCurrentPlayer(Player.O);
            }
        }
        else if (session.getCurrentPlayer() == Player.O) {
            if (session.getPlayerO() == null)
                session = makeComputerMove(session, -value);
            else session = makePlayerMove(session, x ,y, value);

            if (session.getStatus() == GameStatus.IN_PROGRESS) {
                session.setCurrentPlayer(Player.X);
            }
        }

        return gameRepository.save(session);
    }

    @Override
    public boolean validatingPlayingField(GameSession session, int x, int y) {
        return session.getBoard().takeValue(x, y) == 0;
    }

    @Override
    public GameSession makeComputerMove(GameSession session, int computerValue) {
        int[] bestMove = minMax.findBestMove(session.getBoard(), computerValue);

        if (bestMove != null) {
            session.getBoard().putValue(bestMove[0], bestMove[1], computerValue);

            if (rules.isWinner(session.getBoard(), computerValue)) {
                session.setStatus(GameStatus.O_WON);
            } else if (rules.isDraw(session.getBoard())) {
                session.setStatus(GameStatus.DRAW);
            }
        }

        return session;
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
