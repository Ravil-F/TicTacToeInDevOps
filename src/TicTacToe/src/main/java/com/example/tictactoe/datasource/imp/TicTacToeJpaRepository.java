package com.example.tictactoe.datasource.imp;

import com.example.tictactoe.datasource.model.GameSessionEntity;
import org.springframework.data.repository.CrudRepository;

import java.util.UUID;

public interface TicTacToeJpaRepository extends CrudRepository<GameSessionEntity, UUID> {
}
