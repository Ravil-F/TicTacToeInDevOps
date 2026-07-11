package com.example.tictactoe.web.game_session.model;


//DTO - Data Transfer Object
// для принятия от пользователя координаты хода и значения
public class WebMoveRequest {
    private int x;
    private int y;
    private int value;

    public WebMoveRequest() {

    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    public int getValue() {
        return value;
    }

    public void setValue(char value) {
        this.value = value;
    }
}
