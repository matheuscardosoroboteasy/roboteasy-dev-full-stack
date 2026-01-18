package com.rochaherminio.chat_backend.domain.chat.service;

import com.rochaherminio.chat_backend.domain.chat.dto.ChatMessageRequest;
import com.rochaherminio.chat_backend.domain.chat.model.ChatMessage;
import com.rochaherminio.chat_backend.domain.chat.repository.ChatMessageRepository;
import com.rochaherminio.chat_backend.domain.user.model.User;
import com.rochaherminio.chat_backend.domain.user.repository.UserRepository;
import com.rochaherminio.chat_backend.exception.user.UserNotFoundException;

import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ChatService {

        private final ChatMessageRepository chatMessageRepository;
        private final UserRepository userRepository;

        public ChatMessage saveMessage(ChatMessageRequest request, String senderId) {
                User sender = userRepository.findById(Long.parseLong(senderId))
                                .orElseThrow(() -> new UserNotFoundException("Sender not found when saving message"));

                User recipient = userRepository.findById(request.recipientId())
                                .orElseThrow(() -> new UserNotFoundException(
                                                "Recipient not found when saving message"));

                ChatMessage message = ChatMessage.builder()
                                .content(request.content())
                                .sender(sender)
                                .recipient(recipient)
                                .build();

                return chatMessageRepository.save(message);
        }

        public Page<ChatMessage> getConversationHistory(Long userId1, Long userId2,
                        Pageable pageable) {
                User user1 = userRepository.findById(userId1)
                                .orElseThrow(() -> new UserNotFoundException(
                                                "User 1 not found when getting conversation history"));

                User user2 = userRepository.findById(userId2)
                                .orElseThrow(() -> new UserNotFoundException(
                                                "User 2 not found when getting conversation history"));

                return chatMessageRepository.findConversation(user1, user2, pageable);
        }
}