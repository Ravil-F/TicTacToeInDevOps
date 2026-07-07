package com.example.tictactoe.datasource.user.mapper;

import com.example.tictactoe.datasource.user.imp.UserMapper;
import com.example.tictactoe.datasource.user.model.UserEntity;
import com.example.tictactoe.domain.user.model.User;

public class UserMapperImp implements UserMapper {

    public UserMapperImp() {
    }

    @Override
    public User toDomain(UserEntity userEntity) {
        if(userEntity == null) return null;
        return new User(userEntity.getId(),
                userEntity.getLogin(),
                userEntity.getPassword());
    }

    @Override
    public UserEntity toEntity(User user) {
        if(user == null) return null;
        UserEntity userEntity = new UserEntity();
        userEntity.setId(user.getId());
        userEntity.setLogin(user.getLogin());
        userEntity.setPassword(user.getPassword());
        return userEntity;
    }
}
