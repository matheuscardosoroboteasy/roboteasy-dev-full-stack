package com.rochaherminio.chat_backend.domain.chat.controller;

import com.rochaherminio.chat_backend.domain.chat.dto.ChatMessageRequest;
import com.rochaherminio.chat_backend.domain.chat.model.ChatMessage;
import com.rochaherminio.chat_backend.domain.chat.service.ChatService;
import lombok.RequiredArgsConstructor;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

import java.security.Principal;

@Controller
@RequiredArgsConstructor
public class ChatController {

    private final ChatService chatService;
    private final SimpMessagingTemplate messagingTemplate;

    @MessageMapping("/chat")
    public void processMessage(@Payload ChatMessageRequest request, Principal principal) {
        ChatMessage savedMsg = chatService.saveMessage(request, principal.getName());

        messagingTemplate.convertAndSendToUser(
                String.valueOf(savedMsg.getRecipient().getId()),
                "/queue/messages",
                savedMsg);

        messagingTemplate.convertAndSendToUser(
                String.valueOf(savedMsg.getSender().getId()),
                "/queue/messages",
                savedMsg);
    }
}