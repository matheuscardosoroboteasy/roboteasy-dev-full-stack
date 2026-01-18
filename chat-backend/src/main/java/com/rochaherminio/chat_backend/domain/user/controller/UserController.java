package com.rochaherminio.chat_backend.domain.user.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rochaherminio.chat_backend.domain.user.dto.UserResponse;
import com.rochaherminio.chat_backend.domain.user.service.UserService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/online")
    public ResponseEntity<List<UserResponse>> getOnlineUsers() {

        var users = userService.findOnlineUsers();
        var response = users.stream()
                .map(UserResponse::fromUser)
                .toList();

        return ResponseEntity.ok(response);
    }
}
