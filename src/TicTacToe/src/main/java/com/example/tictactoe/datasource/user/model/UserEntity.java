package com.example.tictactoe.datasource.user.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.util.UUID;

@Entity
@Table(name="Users")
public class UserEntity {

    @Id
    private UUID id;

    // unique = true - название в поле не может быть одинаковое
    // nullable = false - обязательное поле
    @Column(name="login", unique = true, nullable = false)
    private String login;

    @Column(name="password", nullable = false)
    private String password;

    public UserEntity() {
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
