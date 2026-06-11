package com.example.tictactoe.di;

import com.example.tictactoe.datasource.imp.DsMapper;
import com.example.tictactoe.datasource.imp.GameRepository;
import com.example.tictactoe.datasource.mapper.DsMapperImp;
import com.example.tictactoe.datasource.repository.InMemoryGameRepository;
import com.example.tictactoe.datasource.storage.GameStorage;
import com.example.tictactoe.domain.imp.TicTacService;
import com.example.tictactoe.domain.service.TicTacServiceImp;
import com.example.tictactoe.web.mapper.WebMapperImp;
import com.example.tictactoe.web.model.WebModel;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.context.annotation.Scope;

import com.example.tictactoe.utils.CommonProperties;
import com.example.tictactoe.domain.model.Board;
import com.example.tictactoe.domain.algorithm.MinMaxAlgorithm;
import com.example.tictactoe.domain.imp.GameRules;
import com.example.tictactoe.domain.model.GameSession;
import com.example.tictactoe.domain.model.TicTacRulesImp;

@Configuration
@PropertySource("classpath:common.properties")
public class TicTacConfiguration {

    @Bean
    public CommonProperties commonProperties(@Value("${board.size}") int size) {
        if (size <= 0)
            throw new IllegalArgumentException(
                "Error: board.size must be positive, but got: " + size);
        return new CommonProperties(size);
    }

    @Bean
    @Scope("prototype")
    public Board board(CommonProperties commonProperties) {
        return new Board(commonProperties.getSize());
    }

    @Bean
    @Scope("prototype")
    public GameSession gameSession(Board board) {
        return new GameSession(board);
    }

    @Bean
    @Scope("prototype")
    public WebModel webModel(CommonProperties commonProperties) {
        return new WebModel(commonProperties);
    }

    @Bean
    public WebMapperImp webMapperImp(CommonProperties commonProperties) {
        return new WebMapperImp(commonProperties);
    }

    @Bean
    public DsMapperImp dsMapperImp(CommonProperties commonProperties) {
        return new DsMapperImp(commonProperties);
    }

    @Bean
    public GameStorage gameStorage() {
        return new GameStorage();
    }

    @Bean
    public InMemoryGameRepository inMemoryGameRepository(GameStorage storage, DsMapper mapper) {
        return new InMemoryGameRepository(storage, mapper);
    }

    @Bean
    public GameRules ticTacRules(Board board) {
        return new TicTacRulesImp();
    }

    @Bean
    public MinMaxAlgorithm MinMaxAlgorithm(GameRules rules) {
        return new MinMaxAlgorithm(rules);
    }

    @Bean
    public TicTacService ticTacServiceImp(GameRepository gameRepository,
                                          GameRules rules,
                                          MinMaxAlgorithm minMax,
                                          CommonProperties commonProperties) {
        return new TicTacServiceImp(gameRepository, rules, minMax, commonProperties);
    }
}
