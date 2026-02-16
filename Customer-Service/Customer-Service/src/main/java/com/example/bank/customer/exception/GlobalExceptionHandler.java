package com.example.bank.customer.exception;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(CustomerNotFoundException.class)
    public String handleNotFound(CustomerNotFoundException ex) {
        return ex.getMessage();
    }
}
