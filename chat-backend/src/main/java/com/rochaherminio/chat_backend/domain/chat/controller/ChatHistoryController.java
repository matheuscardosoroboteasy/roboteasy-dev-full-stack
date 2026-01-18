package com.rochaherminio.chat_backend.domain.chat.controller;

import com.rochaherminio.chat_backend.domain.chat.model.ChatMessage;
import com.rochaherminio.chat_backend.domain.chat.service.ChatService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/chat")
@RequiredArgsConstructor
public class ChatHistoryController {

    private final ChatService chatService;

    @GetMapping("/history")
    public ResponseEntity<Page<ChatMessage>> getConversationHistory(
            @RequestParam Long user1,
            @RequestParam Long user2,
            @PageableDefault(size = 20) Pageable pageable) {

        return ResponseEntity.ok(chatService.getConversationHistory(user1, user2, pageable));
    }
}