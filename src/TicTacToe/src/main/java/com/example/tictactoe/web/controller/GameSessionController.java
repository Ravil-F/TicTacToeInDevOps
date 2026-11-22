package com.example.tictactoe.web.controller;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.*;

import com.example.tictactoe.domain.service.GameSessionService;
import com.example.tictactoe.web.mapper.WebGameSessionMapper;
import com.example.tictactoe.web.model.WebCreateGameMode;
import com.example.tictactoe.web.model.WebMoveRequest;
import com.example.tictactoe.web.model.WebGameSessionModel;
import com.example.tictactoe.domain.model.GameSession;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/tictactoe")
public class GameSessionController {
    private final GameSessionService service;
    private final WebGameSessionMapper webMapper;


    public GameSessionController(GameSessionService service, WebGameSessionMapper web) {
        this.service = service;
        this.webMapper = web;
    }

    @GetMapping("/game/{id}")
    public WebGameSessionModel getGame(@PathVariable UUID id) {
        GameSession session = service.getGame(id);
        return webMapper.toWeb(session);
    }

    //просмотр всех игр
    @GetMapping("/game/full")
    public List<WebGameSessionModel> getAllGames() {
        return service.getAllGames().stream()
            .map(webMapper::toWeb)
            .collect(Collectors.toList());
    }

    //создание игры
    @PostMapping("/game")
    public WebGameSessionModel createGame(@RequestBody WebCreateGameMode mode
                                            ,HttpServletRequest request) {
        UUID userID = (UUID) request.getAttribute("userId");
        GameSession session = service.createGame(userID, mode.getMode());
        return webMapper.toWeb(session);
    }

    @PostMapping("/game/move/{id}")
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
    @PostMapping("/game/{id}/join")
    public WebGameSessionModel addingSecondPlayer(@PathVariable UUID id,
                                                  HttpServletRequest request){
        UUID userID = (UUID) request.getAttribute("userId");
        GameSession gameSession = service.addingSecondPlayer(id, userID);
        return webMapper.toWeb(gameSession);
    }
}
