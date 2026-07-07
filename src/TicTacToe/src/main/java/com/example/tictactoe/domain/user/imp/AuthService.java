package com.example.tictactoe.domain.user.imp;

import com.example.tictactoe.domain.user.model.User;
import com.example.tictactoe.web.user.model.SingUpRequest;

public interface AuthService {
   public boolean registration(SingUpRequest request);
   public User credential(String credential);
}