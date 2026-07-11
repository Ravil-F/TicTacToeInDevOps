package com.example.tictactoe.web.game_session.mapper;

import com.example.tictactoe.domain.game_session.model.Board;
import com.example.tictactoe.domain.game_session.model.GameSession;
import com.example.tictactoe.utils.CommonProperties;
import com.example.tictactoe.web.game_session.imp.WebGameSessionMapper;
import com.example.tictactoe.web.game_session.model.WebGameSessionModel;

public class WebGameSessionMapperImp implements WebGameSessionMapper {
    private final CommonProperties commonProperties;

    public WebGameSessionMapperImp(CommonProperties commonProperties) {
        this.commonProperties = commonProperties;
    }

    @Override
    public WebGameSessionModel toWeb(GameSession gameSession) {
        if (gameSession == null)
            return null;

        WebGameSessionModel newWebModel = new WebGameSessionModel(commonProperties);
        newWebModel.setId(gameSession.getUuid());
        newWebModel.setMatrix(gameSession.getBoard().getMatrix());
        newWebModel.setCurrentPlayer(gameSession.getCurrentPlayer().name());
        newWebModel.setStatus(gameSession.getStatus().name());
        newWebModel.setPlayerX(gameSession.getPlayerX());
        newWebModel.setPlayerO(gameSession.getPlayerO());
        return newWebModel;
    }

    @Override
    public Board toDomain(WebGameSessionModel webModel) {
        if (webModel == null)
            return null;

        Board board = new Board(commonProperties.getSize());
        board.setMatrix(webModel.getMatrix());
        return board;
    }
}
