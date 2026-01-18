package com.rochaherminio.chat_backend.domain.user.dto;

import com.rochaherminio.chat_backend.domain.user.model.User;

public record UserResponse(Long id, String username, boolean online) {
    public static UserResponse fromUser(User user) {
        return new UserResponse(user.getId(), user.getUsername(), user.isOnline());
    }
}
