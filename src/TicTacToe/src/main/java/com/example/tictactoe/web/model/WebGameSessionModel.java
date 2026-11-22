package com.example.tictactoe.web.model;

import java.util.UUID;

//DTO - Data Transfer Object
// для принятия от пользователя игру
public class WebGameSessionModel {
    private UUID id;
    private int[][] matrix;
    private String status;
    private String currentPlayer;
    private UUID playerX;
    private UUID playerO;

    public WebGameSessionModel() {
        this.matrix = new int[3][3];
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public int[][] getMatrix() {
        return matrix;
    }

    public void setMatrix(int[][] matrix) {
        this.matrix = matrix;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getCurrentPlayer() {
        return currentPlayer;
    }

    public void setCurrentPlayer(String currentPlayer) {
        this.currentPlayer = currentPlayer;
    }

    public UUID getPlayerX() {
        return playerX;
    }

    public void setPlayerX(UUID playerX) {
        this.playerX = playerX;
    }

    public UUID getPlayerO() {
        return playerO;
    }

    public void setPlayerO(UUID playerO) {
        this.playerO = playerO;
    }
}
