package com.example.tictactoe.web.game_session.controller;

import com.example.tictactoe.web.game_session.model.WebCreateGameMode;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.example.tictactoe.datasource.user.imp.UserRepository;
import com.example.tictactoe.web.game_session.imp.WebGameSessionMapper;
import com.example.tictactoe.web.game_session.model.WebMoveRequest;
import com.example.tictactoe.web.game_session.model.WebGameSessionModel;
import com.example.tictactoe.domain.game_session.imp.GameSessionService;
import com.example.tictactoe.domain.game_session.model.GameSession;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
public class GameSessionController {
    private final GameSessionService service;
    private final WebGameSessionMapper webMapper;

    private final UserRepository userRepository;

    public GameSessionController(GameSessionService service, WebGameSessionMapper web, UserRepository user) {
        this.service = service;
        this.webMapper = web;
        this.userRepository = user;
    }

    @GetMapping("/tictactoe/{id}")
    public WebGameSessionModel getGame(@PathVariable UUID id) {
        GameSession session = service.getGame(id);
        return webMapper.toWeb(session);
    }

    //просмотр всех игр
    @GetMapping("/tictactoe/game")
    public List<WebGameSessionModel> getAllGames() {
        return service.getAllGames().stream()
            .map(webMapper::toWeb)
            .collect(Collectors.toList());
    }

    //создание игры
    @PostMapping("/tictactoe")
    public WebGameSessionModel createGame(@RequestBody WebCreateGameMode mode
                                            ,HttpServletRequest request) {
        UUID userID = (UUID) request.getAttribute("userId");
        GameSession session = service.createGame(userID, mode.getMode());
        return webMapper.toWeb(session);
    }

    @PostMapping("/tictactoe/{id}")
    public WebGameSessionModel makeMove(@PathVariable("id") UUID id,
                                        @RequestBody WebMoveRequest request,
                                        HttpServletRequest httpServletRequest) {
        UUID userID = (UUID)httpServletRequest.getAttribute("userId");
        GameSession session = service.makeMove(id, request.getX(),
            request.getY(),
            request.getValue(),
                userID);
        return webMapper.toWeb(session);
    }

    //для игры с другим игроком
    @PostMapping("/tictactoe/game/{id}/join")
    public WebGameSessionModel addingSecondPlayer(@PathVariable UUID id,
                                                  HttpServletRequest request){
        UUID userID = (UUID) request.getAttribute("userId");
        GameSession gameSession = service.addingSecondPlayer(id, userID);
        return webMapper.toWeb(gameSession);
    }

    @GetMapping("/tictactoe/game/twoplayer")
    public List<WebGameSessionModel> getGameTwoPlayer(){
        return service.getAvailableGame().stream()
                .map(webMapper::toWeb)
                .collect(Collectors.toList());
    }
}
