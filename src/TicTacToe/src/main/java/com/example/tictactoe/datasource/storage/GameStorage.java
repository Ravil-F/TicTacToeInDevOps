package com.example.tictactoe.datasource.storage;

import com.example.tictactoe.datasource.model.GameSessionEntity;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class GameStorage {
    private Map<UUID, GameSessionEntity> map = new ConcurrentHashMap<>();

    public GameStorage() {
    }

    public GameSessionEntity save(GameSessionEntity entity) {
        map.put(entity.getId(), entity);
        return entity;
    }

    public void deleteById(UUID id) {
        map.remove(id);
    }

    public Optional<GameSessionEntity> findById(UUID id) {
        return Optional.ofNullable(map.get(id));
    }

    public boolean existById(UUID id) {
        return map.containsKey(id);
    }

    public List<GameSessionEntity> findAll() {
        return new ArrayList<>(map.values());
    }
}
