package com.rochaherminio.chat_backend.domain.chat.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ChatMessageRequest(
                @NotBlank(message = "The message content cannot be empty.") String content,
                @NotNull(message = "The recipient ID cannot be null.") Long recipientId) {
}
