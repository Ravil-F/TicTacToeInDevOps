package com.example.tictactoe.domain.user.imp;

import com.example.tictactoe.web.user.model.SingUpRequest;

import java.util.UUID;

public interface AuthService {
   public boolean registration(SingUpRequest request);
   public UUID credential(String credential);
}