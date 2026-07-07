package com.example.tictactoe.datasource.user.imp;

import com.example.tictactoe.datasource.user.model.UserEntity;
import com.example.tictactoe.domain.user.model.User;

public interface UserMapper {
    public User toDomain(UserEntity userEntity);
    public UserEntity toEntity(User user);
}
