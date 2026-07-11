package com.example.tictactoe.datasource.game_session.model;

import jakarta.persistence.*;
import java.util.UUID;

@Entity
@Table(name="Game_Session")
public class GameSessionEntity {

    @Id
    private UUID id;

    @Column(name="game_status", nullable = false)
    private String gameStatus;

    @Column(name="current_player", nullable = false)
    private String currentPlayer;

    @Column(name="matrix_json", columnDefinition="TEXT")
    private String matrixJson;

    @Column(name="player_x")
    private UUID playerX;

    @Column(name="player_o")
    private UUID playerO;

    public GameSessionEntity() {
    }

    public UUID getId() {
        return this.id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getMatrixJson() {
        return matrixJson;
    }

    public void setMatrixJson(String matrixJson) {
        this.matrixJson = matrixJson;
    }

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
