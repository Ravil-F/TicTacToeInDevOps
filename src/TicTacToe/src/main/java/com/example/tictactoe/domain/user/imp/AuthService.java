package com.example.tictactoe.domain.user.imp;

public interface AuthService {
    boolean registration(SingUpReqiest request);
    UUID login(String login);
}