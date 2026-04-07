package com.example.springworkshop.exception;

import org.springframework.web.bind.annotation.ControllerAdvice;

@ControllerAdvice
public class GlobalExceptionHandler {

    // TODO EXERCISE 6: Add an @ExceptionHandler method that catches TaskNotFoundException
    // (or IllegalArgumentException) and returns a polite JSON error with HTTP 404 or 400.
}
