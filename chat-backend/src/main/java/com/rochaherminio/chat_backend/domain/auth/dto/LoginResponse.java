package com.rochaherminio.chat_backend.domain.auth.dto;

public record LoginResponse(Long userId, String username, String token) {

}
