package com.example.tictactoe.web.game_session.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.example.tictactoe.datasource.user.imp.UserRepository;
import com.example.tictactoe.domain.user.model.User;
import com.example.tictactoe.web.game_session.imp.WebMapper;
import com.example.tictactoe.web.game_session.model.MoveRequest;
import com.example.tictactoe.web.game_session.model.WebModel;
import com.example.tictactoe.domain.game_session.imp.GameSessionService;
import com.example.tictactoe.domain.game_session.model.GameSession;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
public class WebController {
    private final GameSessionService service;
    private final WebMapper webMapper;

    private final UserRepository userRepository;

    public WebController(GameSessionService service, WebMapper web, UserRepository user) {
        this.service = service;
        this.webMapper = web;
        this.userRepository = user;
    }

    @GetMapping("/tictactoe/{id}")
    public WebModel getGame(@PathVariable UUID id) {
        GameSession session = service.getGame(id);
        return webMapper.toWeb(session);
    }

    @GetMapping("/tictactoe/game")
    public List<WebModel> getAllGames() {
        return service.getAllGames().stream()
            .map(webMapper::toWeb)
            .collect(Collectors.toList());
    }

    @PostMapping("/tictactoe")
    public WebModel createGame() {
        GameSession session = service.createGame();
        return webMapper.toWeb(session);
    }

    @PostMapping("/tictactoe/{id}")
    public WebModel makeMove(@PathVariable("id") UUID id, @RequestBody MoveRequest request) {
        GameSession session = service.makeMove(id, request.getX(),
            request.getY(),
            request.getValue());
        return webMapper.toWeb(session);
    }

    //Для пользователя
    @PostMapping("/tictactoe/user")
    public User createUser(@RequestBody User user){
        return userRepository.save(user);
    }
}
