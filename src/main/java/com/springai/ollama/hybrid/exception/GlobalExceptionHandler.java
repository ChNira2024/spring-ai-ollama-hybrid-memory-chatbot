package com.springai.ollama.hybrid.exception;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(UnsafeInputException.class)
    public ResponseEntity<?> handleUnsafe(UnsafeInputException ex) {
        return ResponseEntity.badRequest()
                .body(Map.of(
                        "error", ex.getMessage(),
                        "status", 400
                ));
    }
    
    @ExceptionHandler(ChatException.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public String handleChatException(ChatException ex) {
        return "Error: " + ex.getMessage();
    }

    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public ResponseEntity<?> handleGeneral(Exception ex) {
        return ResponseEntity.internalServerError()
                .body(Map.of(
                        "error", "Something went wrong",
                        "status", 500
                ));
    }
}