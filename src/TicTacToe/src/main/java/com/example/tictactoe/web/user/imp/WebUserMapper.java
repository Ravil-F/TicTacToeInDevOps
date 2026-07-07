package com.example.tictactoe.web.user.imp;

import com.example.tictactoe.domain.user.model.User;
import com.example.tictactoe.web.user.model.SingUpRequest;
import com.example.tictactoe.web.user.model.WebUserModel;

public interface WebUserMapper {
    public WebUserModel toWeb(User user);
    public User toDomain(SingUpRequest request);
}
