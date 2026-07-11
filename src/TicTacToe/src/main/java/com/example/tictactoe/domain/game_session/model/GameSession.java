package com.example.tictactoe.domain.game_session.model;

import com.example.tictactoe.domain.game_session.enum_type.GameStatus;
import com.example.tictactoe.domain.game_session.enum_type.Player;

import java.util.UUID;

final public class GameSession {
    private final Board board;
    private final UUID uuid;
    private GameStatus status;
    private Player currentPlayer;
    private UUID playerX;
    private UUID playerO;

    public GameSession(UUID id, Board board, GameStatus gameStatus, Player player, UUID playerX, UUID playerO) {
        this.uuid = id;
        this.board = board;
        this.currentPlayer = player;
        this.status = gameStatus;
        this.playerX = playerX;
        this.playerO = playerO;
    }

    public GameSession(Board board) {
        this.uuid = UUID.randomUUID();
        this.board = board;
        this.status = GameStatus.IN_PROGRESS;
        this.currentPlayer = Player.X;
    }

    public UUID getUuid() {
        return uuid;
    }

    public Board getBoard() {
        return this.board;
    }

    public GameStatus getStatus() {
        return status;
    }

    public void setStatus(GameStatus status) {
        this.status = status;
    }

    public Player getCurrentPlayer() {
        return currentPlayer;
    }

    public void setCurrentPlayer(Player currentPlayer) {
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
