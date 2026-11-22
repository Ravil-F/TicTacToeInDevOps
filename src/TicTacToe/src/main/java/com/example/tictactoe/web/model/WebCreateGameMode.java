package com.example.tictactoe.web.model;

//DTO - Data Transfer Object.
// для принятия от пользователя с кем нужно играть.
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
