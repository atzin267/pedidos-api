package com.atzin.pedidos_api.Exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<String> manejarNoEncontrado(IllegalArgumentException ex) {
        return ResponseEntity.status(404).body(ex.getMessage());
    }
}