package com.example.tictactoe.web.game_session.imp;


import com.example.tictactoe.domain.game_session.model.Board;
import com.example.tictactoe.domain.game_session.model.GameSession;
import com.example.tictactoe.web.game_session.model.WebGameSessionModel;

public interface WebGameSessionMapper {
    public WebGameSessionModel toWeb(GameSession gameSession);

    public Board toDomain(WebGameSessionModel webModel);
}
