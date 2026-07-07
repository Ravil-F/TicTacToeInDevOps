package com.example.tictactoe.domain.game_session.model;

import com.example.tictactoe.domain.game_session.imp.GameRules;

final public class TicTacRulesImp implements GameRules {
    public TicTacRulesImp() {
    }

    @Override
    public boolean isWinner(Board board, int value) {

        byte countHorizon = 0;
        byte countVertical = 0;

        for (int i = 0; i < board.getSize(); i++) {
            countHorizon = 0;
            countVertical = 0;
            for (int j = 0; j < board.getSize(); j++) {
                if (board.takeValue(i, j) == value)
                    countHorizon++;
                if (board.takeValue(j, i) == value)
                    countVertical++;
            }
            if ((countHorizon == board.getSize()) || (countVertical == board.getSize())) {
                return true;
            }
        }

        countHorizon = 0;
        countVertical = 0;
        for (int i = 0; i < board.getSize(); i++) {
            if (board.takeValue(i, i) == value)
                countHorizon++;
            if (board.takeValue(i, board.getSize() - 1 - i) == value)
                countVertical++;
        }

        if ((countHorizon == board.getSize()) || (countVertical == board.getSize()))
            return true;

        return false;
    }

    @Override
    public boolean isDraw(Board board) {
        for (int i = 0; i < board.getSize(); i++) {
            for (int j = 0; j < board.getSize(); j++) {
                if (board.takeValue(i, j) == 0)
                    return false;
            }
        }
        return true;
    }
}
