package com.example.tictactoe.web.game_session.model;

//DTO - Data Transfer Object.
// для принятия от пользователя с кем нужно играть (компьютер или 2 игрок).
// подавать значения будет pk - компьютер или player - 2 игрок.
public class WebCreateGameMode {
    private String mode;

    public WebCreateGameMode() {
    }

    public String getMode() {
        return mode;
    }

    public void setMode(String mode) {
        this.mode = mode;
    }
}
