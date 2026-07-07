package com.example.tictactoe.domain.game_session.model;

import com.example.tictactoe.domain.game_session.imp.Check;

final public class Board implements Check {
    private int[][] matrix;
    private final int size;

    public Board(int size) {
        if (size <= 0) {
            throw new IllegalArgumentException("Error: board.size must be positive, but got: " + size);
        }
        this.size = size;
        matrix = new int[size][size];
    }

    public int[][] getMatrix() {
        return matrix;
    }

    public int getSize() {
        return size;
    }

    public void setMatrix(int[][] matrix) {
        this.matrix = matrix;
    }

    public int takeValue(int x, int y) {
        return this.matrix[y][x];
    }

    public void putValue(int x, int y, int value) {
        if (!checkCoord(x) || !checkCoord(y)) {
            throw new IllegalArgumentException("Error: X or Y not validation");
        }

        this.matrix[y][x] = value;
    }

    // check method
    @Override
    public boolean checkCoord(int x) {
        return (x >= 0) && (x < size) ? true : false;
    }
}
