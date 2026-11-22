package com.example.tictactoe.datasource.mapper;

import com.example.tictactoe.datasource.model.UserEntity;
import com.example.tictactoe.domain.model.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public UserMapper() {
    }

    public User toDomain(UserEntity userEntity) {
        if(userEntity == null) return null;
        return new User(userEntity.getId(),
                userEntity.getLogin(),
                userEntity.getPassword());
    }

    public UserEntity toEntity(User user) {
        if(user == null) return null;
        UserEntity userEntity = new UserEntity();
        userEntity.setId(user.getId());
        userEntity.setLogin(user.getLogin());
        userEntity.setPassword(user.getPassword());
        return userEntity;
    }
}
