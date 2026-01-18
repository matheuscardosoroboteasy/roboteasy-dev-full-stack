package com.rochaherminio.chat_backend.exception.auth;

public class ErrorGeneratingTokenException extends RuntimeException {
    public ErrorGeneratingTokenException(String message) {
        super(message);
    }
}
