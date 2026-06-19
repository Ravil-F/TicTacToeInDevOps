package com.example.tictactoe.datasource.repository;

import com.example.tictactoe.datasource.imp.DsMapper;
import com.example.tictactoe.datasource.imp.GameRepository;
import com.example.tictactoe.datasource.imp.JpaRepository;
import com.example.tictactoe.datasource.model.GameSessionEntity;
import com.example.tictactoe.domain.model.GameSession;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

public class GameRepositoryImp implements GameRepository {

    private final JpaRepository jpaRepository;
    private final DsMapper mapper;

    public GameRepositoryImp(JpaRepository jpaRepository, DsMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }

    @Override
    public GameSession save(GameSession session) {
        GameSessionEntity entity = mapper.toEntity(session);
        GameSessionEntity entitySave = jpaRepository.save(entity);
        return mapper.toDomain(entitySave);
    }

    @Override
    public Optional<GameSession> findById(UUID id) {
        return jpaRepository.findById(id).map(mapper::toDomain);
    }

    @Override
    public List<GameSession> findAll() {
        return jpaRepository.findAll().stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public boolean existsById(UUID id) {
        return jpaRepository.existsById(id);
    }

    @Override
    public void deleteById(UUID id) {
        jpaRepository.deleteById(id);
    }
}
