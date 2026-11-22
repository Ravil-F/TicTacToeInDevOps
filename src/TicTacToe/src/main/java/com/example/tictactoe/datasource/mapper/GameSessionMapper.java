package com.example.tictactoe.datasource.mapper;

import com.example.tictactoe.datasource.model.GameSessionEntity;
import com.example.tictactoe.domain.enum_type.GameStatus;
import com.example.tictactoe.domain.enum_type.Player;
import com.example.tictactoe.domain.model.Board;
import com.example.tictactoe.domain.model.GameSession;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Component;

@Component
public class GameSessionMapper {
    private ObjectMapper objectMapper;

    public GameSessionMapper() {
        this.objectMapper = new ObjectMapper();
    }

    private int[][] stringToMatrix(String json){
        try {
            return objectMapper.readValue(json, int[][].class);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Failed to parse JSON to matrix", e);
        }
    }

    private String matrixToString(int[][] matrix){
        try{
            return objectMapper.writeValueAsString(matrix);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Failed to parse matrix to JSON", e);
        }
    }

    public GameSession toDomain(GameSessionEntity entity) {
        if (entity == null)
            return null;

        Board board = new Board(3);
        int[][] tmp_matrix = stringToMatrix(entity.getMatrixJson());
        board.setMatrix(tmp_matrix);

        GameSession gameSession = new GameSession(entity.getId(), board,
            GameStatus.valueOf(entity.getGameStatus()),
            Player.valueOf(entity.getCurrentPlayer()),
                entity.getPlayerX(),
                entity.getPlayerO());

        return gameSession;
    }

    public GameSessionEntity toEntity(GameSession gameSession) {
        String string_matrix = matrixToString(gameSession.getBoard().getMatrix());

        GameSessionEntity entity = new GameSessionEntity();
        entity.setId(gameSession.getUuid());
        entity.setMatrixJson(string_matrix);
        entity.setGameStatus(gameSession.getStatus().name());
        entity.setCurrentPlayer(gameSession.getCurrentPlayer().name());
        entity.setPlayerX((gameSession.getPlayerX()));
        entity.setPlayerO(gameSession.getPlayerO());
        return entity;
    }
}
