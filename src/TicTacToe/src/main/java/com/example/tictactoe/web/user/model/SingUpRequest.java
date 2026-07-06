package com.example.tictactoe.web.user.model;

public class SingUpRequest {
    private String login;
    private String password;

    public SingUpRequest() {
    }

    public SingUpRequest(String login, String password) {
        this.login = login;
        this.password = password;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}