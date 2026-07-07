package com.example.tictactoe.web.game_session.imp;


import com.example.tictactoe.domain.game_session.model.Board;
import com.example.tictactoe.domain.game_session.model.GameSession;
import com.example.tictactoe.web.game_session.model.WebModel;

public interface WebMapper {
    public WebModel toWeb(GameSession gameSession);

    public Board toDomain(WebModel webModel);
}
