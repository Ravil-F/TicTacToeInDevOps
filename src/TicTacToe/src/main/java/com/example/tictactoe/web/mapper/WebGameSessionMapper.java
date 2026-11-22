package com.example.tictactoe.web.mapper;

import com.example.tictactoe.domain.model.Board;
import com.example.tictactoe.domain.model.GameSession;
import com.example.tictactoe.web.model.WebGameSessionModel;
import org.springframework.stereotype.Component;

@Component
public class WebGameSessionMapper {

    public WebGameSessionMapper() {
    }

    public WebGameSessionModel toWeb(GameSession gameSession) {
        if (gameSession == null)
            return null;

        WebGameSessionModel newWebModel = new WebGameSessionModel();
        newWebModel.setId(gameSession.getUuid());
        newWebModel.setMatrix(gameSession.getBoard().getMatrix());
        newWebModel.setCurrentPlayer(gameSession.getCurrentPlayer().name());
        newWebModel.setStatus(gameSession.getStatus().name());
        newWebModel.setPlayerX(gameSession.getPlayerX());
        newWebModel.setPlayerO(gameSession.getPlayerO());
        return newWebModel;
    }

    public Board toDomain(WebGameSessionModel webModel) {
        if (webModel == null)
            return null;

        Board board = new Board(3);
        board.setMatrix(webModel.getMatrix());
        return board;
    }
}
