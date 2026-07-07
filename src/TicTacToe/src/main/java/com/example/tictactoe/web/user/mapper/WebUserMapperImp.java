package com.example.tictactoe.web.user.mapper;

import com.example.tictactoe.domain.user.model.User;
import com.example.tictactoe.web.user.imp.WebUserMapper;
import com.example.tictactoe.web.user.model.SingUpRequest;
import com.example.tictactoe.web.user.model.WebUserModel;

public class WebUserMapperImp implements WebUserMapper {
    public WebUserMapperImp() {
    }

    @Override
    public WebUserModel toWeb(User user) {
        return new WebUserModel(user.getId(), user.getLogin());
    }

    @Override
    public User toDomain(SingUpRequest request) {
        return new User(request.getLogin(), request.getPassword());
    }
}
