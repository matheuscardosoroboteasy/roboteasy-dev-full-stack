package com.rochaherminio.chat_backend.domain.auth.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RegisterRequest(
                @NotBlank(message = "Username is required") String username,
                @NotBlank(message = "Password is required") @Size(min = 6, message = "Password must have at least 6 characters") String password) {
}
