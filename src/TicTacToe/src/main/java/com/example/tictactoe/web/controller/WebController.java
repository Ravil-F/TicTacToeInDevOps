package com.example.tictactoe.web.controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.example.tictactoe.web.imp.WebMapper;
import com.example.tictactoe.web.model.MoveRequest;
import com.example.tictactoe.web.model.WebModel;
import com.example.tictactoe.domain.imp.TicTacService;
import com.example.tictactoe.domain.model.GameSession;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
public class WebController {
    private final TicTacService service;
    private WebMapper webMapper;

    public WebController(TicTacService service, WebMapper web) {
        this.service = service;
        this.webMapper = web;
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
}
