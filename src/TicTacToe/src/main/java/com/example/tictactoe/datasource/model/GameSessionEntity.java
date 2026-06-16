package com.example.tictactoe.datasource.model;

import jakarta.persistence.*;

import java.util.UUID;

@Entity
@Table(name="Game_Session")
public class GameSessionEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
//    private int[][] matrix;

    @Column(name="game_status", nullable = false)
    private String gameStatus;

    @Column(name="current_player", nullable = false)
    private String currentPlayer;

    public GameSessionEntity() {
    }

    public UUID getId() {
        return this.id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

//    public int[][] getMatrix() {
//        return matrix;
//    }
//
//    public void setMatrix(int[][] matrix) {
//        this.matrix = matrix;
//    }

    public String getGameStatus() {
        return gameStatus;
    }

    public void setGameStatus(String gameStatus) {
        this.gameStatus = gameStatus;
    }

    public String getCurrentPlayer() {
        return currentPlayer;
    }

    public void setCurrentPlayer(String currentPlayer) {
        this.currentPlayer = currentPlayer;
    }
}
