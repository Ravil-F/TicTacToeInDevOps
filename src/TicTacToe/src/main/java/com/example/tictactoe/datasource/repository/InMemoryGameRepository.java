package com.example.tictactoe.datasource.repository;

import com.example.tictactoe.datasource.imp.DsMapper;
import com.example.tictactoe.datasource.imp.GameRepository;
import com.example.tictactoe.datasource.model.GameSessionEntity;
import com.example.tictactoe.datasource.storage.GameStorage;
import com.example.tictactoe.domain.model.GameSession;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

public class InMemoryGameRepository implements GameRepository {
    private GameStorage storage;
    private final DsMapper mapper;

    public InMemoryGameRepository(GameStorage storage, DsMapper mapper) {
        this.storage = storage;
        this.mapper = mapper;
    }

    @Override
    public GameSession save(GameSession session) {
        GameSessionEntity entity = mapper.toEntity(session);
        storage.save(entity);
        return mapper.toDomain(entity);
    }

    @Override
    public void deleteById(UUID id) {
        storage.deleteById(id);
    }

    @Override
    public Optional<GameSession> findById(UUID id) {
        return storage.findById(id).map(mapper::toDomain);
    }

    @Override
    public boolean existById(UUID id) {
        return storage.existById(id);
    }

    @Override
    public List<GameSession> findAll() {
        return storage.findAll().stream()
            .map(mapper::toDomain)
            .collect(Collectors.toList());
    }
}
