package com.rochaherminio.chat_backend.domain.user.service;

import java.util.List;
import java.util.Optional;

import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.rochaherminio.chat_backend.domain.user.dto.UserResponse;
import com.rochaherminio.chat_backend.domain.user.model.User;
import com.rochaherminio.chat_backend.domain.user.repository.UserRepository;
import com.rochaherminio.chat_backend.exception.auth.UserAlreadyExistsException;
import com.rochaherminio.chat_backend.exception.user.UserNotFoundException;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@org.springframework.transaction.annotation.Transactional
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final SimpMessagingTemplate messagingTemplate;

    public Optional<User> findUserById(Long id) {
        return userRepository.findById(id);
    }

    public void resetAllUsersOffline() {
        userRepository.resetAllOnlineStatus();
    }

    public User createUser(User user) {
        if (userRepository.existsByUsername(user.getUsername())) {
            throw new UserAlreadyExistsException(
                    "Username already exists");
        }

        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setOnline(true);

        return userRepository.save(user);
    }

    @Transactional(readOnly = true)
    public List<User> findOnlineUsers() {
        return userRepository.findByOnlineTrue();
    }

    public void updateOnlineStatus(Long id, boolean online) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User not found"));

        user.setOnline(online);
        userRepository.save(user);
        UserResponse response = UserResponse.fromUser(user);

        messagingTemplate.convertAndSend("/topic/public", response);
    }

}
