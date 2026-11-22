package com.example.tictactoe.web.mapper;

import com.example.tictactoe.domain.model.User;
import com.example.tictactoe.web.model.SingUpRequest;
import com.example.tictactoe.web.model.WebUserModel;
import org.springframework.stereotype.Component;

@Component
public class WebUserMapper {
    public WebUserMapper() {
    }

    public WebUserModel toWeb(User user) {
        return new WebUserModel(user.getId(), user.getLogin());
    }

    public User toDomain(SingUpRequest request) {
        return new User(request.getLogin(), request.getPassword());
    }
}
