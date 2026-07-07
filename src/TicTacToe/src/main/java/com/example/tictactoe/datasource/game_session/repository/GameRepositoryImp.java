package com.example.tictactoe.datasource.game_session.repository;

import com.example.tictactoe.datasource.game_session.imp.GameSessionMapper;
import com.example.tictactoe.datasource.game_session.imp.GameRepository;
import com.example.tictactoe.datasource.game_session.imp.GameSessionJpaRepository;
import com.example.tictactoe.datasource.game_session.model.GameSessionEntity;
import com.example.tictactoe.domain.game_session.model.GameSession;

import java.util.*;
import java.util.stream.Collectors;

public class GameRepositoryImp implements GameRepository {

    private final GameSessionJpaRepository gameSessionJpaRepository;
    private final GameSessionMapper mapper;

    public GameRepositoryImp(GameSessionJpaRepository gameSessionJpaRepository, GameSessionMapper mapper) {
        this.gameSessionJpaRepository = gameSessionJpaRepository;
        this.mapper = mapper;
    }

    @Override
    public GameSession save(GameSession session) {
        GameSessionEntity entity = mapper.toEntity(session);
        GameSessionEntity entitySave = gameSessionJpaRepository.save(entity);
        return mapper.toDomain(entitySave);
    }

    @Override
    public Optional<GameSession> findById(UUID id) {
        return gameSessionJpaRepository.findById(id).map(mapper::toDomain);
    }

    @Override
    public List<GameSession> findAll() {
        List<GameSessionEntity> entity = new ArrayList<>();
        gameSessionJpaRepository.findAll().forEach(entity::add);

        return entity.stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public boolean existsById(UUID id) {
        return gameSessionJpaRepository.existsById(id);
    }

    @Override
    public void deleteById(UUID id) {
        gameSessionJpaRepository.deleteById(id);
    }
}
