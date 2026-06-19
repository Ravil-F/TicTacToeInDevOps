package com.example.tictactoe.datasource.mapper;

import com.example.tictactoe.datasource.imp.DsMapper;
import com.example.tictactoe.datasource.model.GameSessionEntity;
import com.example.tictactoe.domain.enum_type.GameStatus;
import com.example.tictactoe.domain.enum_type.Player;
import com.example.tictactoe.domain.model.Board;
import com.example.tictactoe.domain.model.GameSession;
import com.example.tictactoe.utils.CommonProperties;

public class DsMapperImp implements DsMapper{
    private final CommonProperties commonProperties;

    public DsMapperImp(CommonProperties commonProperties) {
        this.commonProperties = commonProperties;
    }

    @Override
    public GameSession toDomain(GameSessionEntity entity) {
        if (entity == null)
            return null;

        Board board = new Board(commonProperties.getSize());
//        board.setMatrix(entity.getMatrix());
        GameSession gameSession = new GameSession(entity.getId(), board,
            GameStatus.valueOf(entity.getGameStatus()),
            Player.valueOf(entity.getCurrentPlayer()));

        return gameSession;
    }

    @Override
    public GameSessionEntity toEntity(GameSession gameSession) {
        GameSessionEntity entity = new GameSessionEntity();
//        entity.setId(gameSession.getUuid());
//        entity.setMatrix(gameSession.getBoard().getMatrix());
        entity.setGameStatus(gameSession.getStatus().name());
        entity.setCurrentPlayer(gameSession.getCurrentPlayer().name());
        return entity;
    }
}
