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
import com.example.tictactoe.domain.game_session.imp.GameSessionService;
import com.example.tictactoe.domain.game_session.service.GameSessionServiceImp;
import com.example.tictactoe.domain.user.imp.AuthService;
import com.example.tictactoe.domain.user.imp.UserService;
import com.example.tictactoe.domain.user.service.AuthServiceImp;
import com.example.tictactoe.domain.user.service.UserServiceImp;
import com.example.tictactoe.web.game_session.mapper.WebGameSessionMapperImp;
import com.example.tictactoe.web.game_session.model.WebGameSessionModel;
import com.example.tictactoe.utils.CommonProperties;
import com.example.tictactoe.domain.algorithm.MinMaxAlgorithm;
import com.example.tictactoe.domain.game_session.imp.GameRules;
import com.example.tictactoe.domain.game_session.model.GameSession;
import com.example.tictactoe.domain.game_session.model.TicTacRulesImp;
import com.example.tictactoe.domain.game_session.model.Board;

import com.example.tictactoe.web.security.AuthFilter;
import com.example.tictactoe.web.user.imp.WebUserMapper;
import com.example.tictactoe.web.user.mapper.WebUserMapperImp;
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

    @Bean
    @Scope("prototype")
    public WebGameSessionModel webModel(CommonProperties commonProperties) {
        return new WebGameSessionModel(commonProperties);
    }

    @Bean
    public WebGameSessionMapperImp webMapperImp(CommonProperties commonProperties) {
        return new WebGameSessionMapperImp(commonProperties);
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

    //для авторизации пользователя
    @Bean
    public UserService userService(UserRepository userRepository){
        return new UserServiceImp(userRepository);
    }

    @Bean
    public AuthService authService(UserService userService){
        return new AuthServiceImp(userService);
    }

    @Bean
    public WebUserMapper webUserMapper(){
        return new WebUserMapperImp();
    }

    //для слоя security
//    @Bean
//    public AuthFilter authFilter(AuthService authService){
//        return new AuthFilter(authService);
//    }
}
