package com.example.tictactoe.datasource.repository;

import com.example.tictactoe.datasource.imp.DsMapper;
import com.example.tictactoe.datasource.imp.GameRepository;
import com.example.tictactoe.datasource.imp.TicTacToeJpaRepository;
import com.example.tictactoe.datasource.model.GameSessionEntity;
import com.example.tictactoe.domain.model.GameSession;

import java.util.*;
import java.util.stream.Collectors;

public class GameRepositoryImp implements GameRepository {

    private final TicTacToeJpaRepository ticTacToeJpaRepository;
    private final DsMapper mapper;

    public GameRepositoryImp(TicTacToeJpaRepository ticTacToeJpaRepository, DsMapper mapper) {
        this.ticTacToeJpaRepository = ticTacToeJpaRepository;
        this.mapper = mapper;
    }

    @Override
    public GameSession save(GameSession session) {
        GameSessionEntity entity = mapper.toEntity(session);

        if(!ticTacToeJpaRepository.existsById(entity.getId()))
            entity.setId(null);

        GameSessionEntity entitySave = ticTacToeJpaRepository.save(entity);
        return mapper.toDomain(entitySave);
    }

    @Override
    public Optional<GameSession> findById(UUID id) {
        return ticTacToeJpaRepository.findById(id).map(mapper::toDomain);
    }

    @Override
    public List<GameSession> findAll() {
        List<GameSessionEntity> entity = new ArrayList<>();
        ticTacToeJpaRepository.findAll().forEach(entity::add);

        return entity.stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public boolean existsById(UUID id) {
        return ticTacToeJpaRepository.existsById(id);
    }

    @Override
    public void deleteById(UUID id) {
        ticTacToeJpaRepository.deleteById(id);
    }
}
