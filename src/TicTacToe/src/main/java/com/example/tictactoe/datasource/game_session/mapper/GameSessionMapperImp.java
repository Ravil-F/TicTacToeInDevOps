package com.example.tictactoe.datasource.game_session.mapper;

import com.example.tictactoe.datasource.game_session.imp.GameSessionMapper;
import com.example.tictactoe.datasource.game_session.model.GameSessionEntity;
import com.example.tictactoe.domain.game_session.enum_type.GameStatus;
import com.example.tictactoe.domain.game_session.enum_type.Player;
import com.example.tictactoe.domain.game_session.model.Board;
import com.example.tictactoe.domain.game_session.model.GameSession;
import com.example.tictactoe.utils.CommonProperties;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class GameSessionMapperImp implements GameSessionMapper {
    private final CommonProperties commonProperties;
    private ObjectMapper objectMapper;

    public GameSessionMapperImp(CommonProperties commonProperties) {
        this.commonProperties = commonProperties;
        this.objectMapper = new ObjectMapper();
    }


    //for job with Json file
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

    //Main method
    @Override
    public GameSession toDomain(GameSessionEntity entity) {
        if (entity == null)
            return null;

        Board board = new Board(commonProperties.getSize());
        int[][] tmp_matrix = stringToMatrix(entity.getMatrixJson());
        board.setMatrix(tmp_matrix);

        GameSession gameSession = new GameSession(entity.getId(), board,
            GameStatus.valueOf(entity.getGameStatus()),
            Player.valueOf(entity.getCurrentPlayer()),
                entity.getPlayerX(),
                entity.getPlayerO());

        return gameSession;
    }

    @Override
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
