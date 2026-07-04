package com.example.tictactoe.domain.user.imp;

public interface AuthService {
   public boolean registration(SingUpReqiest request);
   public UUID login(String login);
}