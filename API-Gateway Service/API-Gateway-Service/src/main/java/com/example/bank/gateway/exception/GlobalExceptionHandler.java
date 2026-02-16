package com.example.bank.gateway.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import reactor.core.publisher.Mono;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(UnauthorizedException.class)
    public Mono<String> handleUnauthorized(UnauthorizedException ex) {
        return Mono.just("Unauthorized: " + ex.getMessage());
    }

    @ExceptionHandler(Exception.class)
    public Mono<String> handleGeneric(Exception ex) {
        return Mono.just("Gateway Error: " + ex.getMessage());
    }
}
