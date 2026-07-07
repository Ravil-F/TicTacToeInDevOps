package com.example.tictactoe.domain.algorithm;

import com.example.tictactoe.domain.game_session.imp.GameRules;
import com.example.tictactoe.domain.game_session.model.Board;

final public class MinMaxAlgorithm {
    private final GameRules rules;

    public MinMaxAlgorithm(GameRules rules) {
        this.rules = rules;
    }

    public int[] findBestMove(Board board, int computerValue) {
        int bestScore = -100;
        int[] bestMove = null;

        for (int i = 0; i < board.getSize(); i++) {
            for (int j = 0; j < board.getSize(); j++) {
                if (board.takeValue(i, j) == 0) {
                    board.putValue(i, j, computerValue);
                    int score = minmaxRecursion(board, false, computerValue);
                    board.putValue(i, j, 0);

                    if (score > bestScore) {
                        bestScore = score;
                        bestMove = new int[] { i, j };
                    }
                }
            }
        }
        return bestMove;
    }

    public int minmaxRecursion(Board board, boolean isComputerTurn, int computerValue) {
        int playerValue = -computerValue;

        if (rules.isWinner(board, computerValue))
            return 10;
        if (rules.isWinner(board, playerValue))
            return -10;
        if (rules.isDraw(board))
            return 0;

        if (isComputerTurn) { // Ход компьютера
            int best = -100;
            for (int i = 0; i < board.getSize(); i++) {
                for (int j = 0; j < board.getSize(); j++) {
                    if (board.takeValue(i, j) == 0) {
                        board.putValue(i, j, computerValue);
                        int score = minmaxRecursion(board, false, computerValue);
                        board.putValue(i, j, 0);
                        best = Math.max(best, score);
                    }
                }
            }
            return best;
        } else { // Ход игрока
            int best = 100;
            for (int i = 0; i < board.getSize(); i++) {
                for (int j = 0; j < board.getSize(); j++) {
                    if (board.takeValue(i, j) == 0) {
                        board.putValue(i, j, playerValue);
                        int score = minmaxRecursion(board, true, computerValue);
                        board.putValue(i, j, 0);
                        best = Math.min(best, score);
                    }
                }
            }
            return best;
        }
    }
}
