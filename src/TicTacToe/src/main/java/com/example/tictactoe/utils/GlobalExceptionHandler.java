package com.example.tictactoe.utils;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ErrorMessage> handlerIllergalArgument(IllegalArgumentException e) {
        ErrorMessage error = new ErrorMessage(e.getMessage());
        return ResponseEntity.status(400).body(error);
    }

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ErrorMessage> handlerRuntime(RuntimeException e) {
        ErrorMessage error = new ErrorMessage(e.getMessage());
        return ResponseEntity.status(404).body(error);
    }
}
