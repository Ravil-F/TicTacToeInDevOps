package com.example.tictactoe.web.imp;

import com.example.tictactoe.domain.model.Board;
import com.example.tictactoe.domain.model.GameSession;
import com.example.tictactoe.web.model.WebModel;

public interface WebMapper {
    public WebModel toWeb(GameSession gameSession);

    public Board toDomain(WebModel webModel);
}
