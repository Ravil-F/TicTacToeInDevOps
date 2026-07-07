package com.example.tictactoe.web.game_session.mapper;

import com.example.tictactoe.domain.game_session.model.Board;
import com.example.tictactoe.domain.game_session.model.GameSession;
import com.example.tictactoe.utils.CommonProperties;
import com.example.tictactoe.web.game_session.imp.WebMapper;
import com.example.tictactoe.web.game_session.model.WebModel;

public class WebMapperImp implements WebMapper {
    private final CommonProperties commonProperties;

    public WebMapperImp(CommonProperties commonProperties) {
        this.commonProperties = commonProperties;
    }

    @Override
    public WebModel toWeb(GameSession gameSession) {
        if (gameSession == null)
            return null;

        WebModel newWebModel = new WebModel(commonProperties);
        newWebModel.setId(gameSession.getUuid());
        newWebModel.setMatrix(gameSession.getBoard().getMatrix());
        newWebModel.setCurrentPlayer(gameSession.getCurrentPlayer().name());
        newWebModel.setStatus(gameSession.getStatus().name());
        return newWebModel;
    }

    @Override
    public Board toDomain(WebModel webModel) {
        if (webModel == null)
            return null;

        Board board = new Board(commonProperties.getSize());
        board.setMatrix(webModel.getMatrix());
        return board;
    }
}
