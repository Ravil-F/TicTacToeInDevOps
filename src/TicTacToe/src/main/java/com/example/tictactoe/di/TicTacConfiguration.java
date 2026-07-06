package com.example.tictactoe.di;

import com.example.tictactoe.datasource.game_session.imp.GameSessionMapper;
import com.example.tictactoe.datasource.game_session.imp.GameRepository;
import com.example.tictactoe.datasource.game_session.imp.GameSessionJpaRepository;
import com.example.tictactoe.datasource.game_session.mapper.GameSessionMapperImp;
import com.example.tictactoe.datasource.game_session.repository.GameRepositoryImp;
import com.example.tictactoe.datasource.user.imp.UserJpaRepository;
import com.example.tictactoe.datasource.user.imp.UserMapper;
import com.example.tictactoe.datasource.user.imp.UserRepository;
import com.example.tictactoe.datasource.user.mapper.UserMapperImp;
import com.example.tictactoe.datasource.user.repository.UserRepositoryImp;
import com.example.tictactoe.domain.imp.GameSessionService;
import com.example.tictactoe.domain.service.GameSessionServiceImp;
import com.example.tictactoe.domain.service.UserServiceImp;
import com.example.tictactoe.domain.user.imp.UserService;
import com.example.tictactoe.web.mapper.WebMapperImp;
import com.example.tictactoe.web.model.WebModel;
import com.example.tictactoe.utils.CommonProperties;
import com.example.tictactoe.domain.model.Board;
import com.example.tictactoe.domain.algorithm.MinMaxAlgorithm;
import com.example.tictactoe.domain.imp.GameRules;
import com.example.tictactoe.domain.model.GameSession;
import com.example.tictactoe.domain.model.TicTacRulesImp;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.context.annotation.Scope;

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

//    @Bean
//    @Scope("prototype")
//    public User user(String login, String password){
//        return new User(login, password);
//    }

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
    public GameSessionMapper gameSessionMapper(CommonProperties commonProperties) {
        return new GameSessionMapperImp(commonProperties);
    }

    @Bean
    public GameRepository gameRepository(GameSessionJpaRepository gameSessionJpaRepository, GameSessionMapper mapper){
        return new GameRepositoryImp(gameSessionJpaRepository, mapper);
    }

    @Bean
    public UserMapper userMapper(){
        return new UserMapperImp();
    }

    @Bean
    public UserRepository userRepository(UserJpaRepository userJpaRepository, UserMapper userMapper){
        return new UserRepositoryImp(userJpaRepository, userMapper);
    }

    @Bean
    public GameRules ticTacRules() {
        return new TicTacRulesImp();
    }

    @Bean
    public MinMaxAlgorithm MinMaxAlgorithm(GameRules rules) {
        return new MinMaxAlgorithm(rules);
    }

    @Bean
    public GameSessionService GameSessionServiceImp(GameRepository gameRepository,
                                               GameRules rules,
                                               MinMaxAlgorithm minMax,
                                               CommonProperties commonProperties) {
        return new GameSessionServiceImp(gameRepository, rules, minMax, commonProperties);
    }

    @Bean
    public UserService userService(UserRepository userRepository){
        return new UserServiceImp(userRepository);
    }
}
