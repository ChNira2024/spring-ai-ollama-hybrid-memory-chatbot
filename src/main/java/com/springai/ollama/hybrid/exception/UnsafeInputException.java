package com.springai.ollama.hybrid.exception;

public class UnsafeInputException extends RuntimeException {
    public UnsafeInputException(String message) {
        super(message);
    }
}
