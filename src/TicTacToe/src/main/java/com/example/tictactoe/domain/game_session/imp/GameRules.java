package com.example.tictactoe.domain.imp;

import com.example.tictactoe.domain.model.Board;

public interface GameRules {
    public boolean isWinner(Board board, int value);

    public boolean isDraw(Board board);
}
