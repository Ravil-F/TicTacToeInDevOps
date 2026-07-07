package com.example.tictactoe.domain.game_session.imp;

import com.example.tictactoe.domain.game_session.model.Board;

public interface GameRules {
    public boolean isWinner(Board board, int value);

    public boolean isDraw(Board board);
}
