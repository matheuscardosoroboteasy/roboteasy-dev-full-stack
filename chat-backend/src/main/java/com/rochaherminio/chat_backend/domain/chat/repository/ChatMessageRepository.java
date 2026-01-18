package com.rochaherminio.chat_backend.domain.chat.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.rochaherminio.chat_backend.domain.chat.model.ChatMessage;
import com.rochaherminio.chat_backend.domain.user.model.User;

@Repository
public interface ChatMessageRepository extends JpaRepository<ChatMessage, Long> {

        @Query("SELECT m FROM ChatMessage m WHERE " +
                        "(m.sender = :user1 AND m.recipient = :user2) OR " +
                        "(m.sender = :user2 AND m.recipient = :user1) " +
                        "ORDER BY m.timestamp DESC")
        Page<ChatMessage> findConversation(User user1, User user2, Pageable pageable);
}