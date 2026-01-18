package com.rochaherminio.chat_backend.exception.auth;

public class UserOrPasswordInvalidException extends RuntimeException {
    public UserOrPasswordInvalidException(String message) {
        super(message);
    }
}
