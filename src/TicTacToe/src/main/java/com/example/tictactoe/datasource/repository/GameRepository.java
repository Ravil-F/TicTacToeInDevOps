package com.example.tictactoe.datasource.repository;

import com.example.tictactoe.datasource.mapper.GameSessionMapper;
import com.example.tictactoe.datasource.model.GameSessionEntity;
import com.example.tictactoe.domain.model.GameSession;
import org.springframework.stereotype.Component;

import java.util.*;
import java.util.stream.Collectors;

@Component
public class GameRepository {

    private final GameSessionJpaRepository gameSessionJpaRepository;
    private final GameSessionMapper mapper;

    public GameRepository(GameSessionJpaRepository gameSessionJpaRepository, GameSessionMapper mapper) {
        this.gameSessionJpaRepository = gameSessionJpaRepository;
        this.mapper = mapper;
    }

    public GameSession save(GameSession session) {
        GameSessionEntity entity = mapper.toEntity(session);
        GameSessionEntity entitySave = gameSessionJpaRepository.save(entity);
        return mapper.toDomain(entitySave);
    }

    public Optional<GameSession> findById(UUID id) {
        return gameSessionJpaRepository.findById(id).map(mapper::toDomain);
    }

    public List<GameSession> findAll() {
        List<GameSessionEntity> entity = new ArrayList<>();
        gameSessionJpaRepository.findAll().forEach(entity::add);

        return entity.stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    public boolean existsById(UUID id) {
        return gameSessionJpaRepository.existsById(id);
    }

    public void deleteById(UUID id) {
        gameSessionJpaRepository.deleteById(id);
    }
}
