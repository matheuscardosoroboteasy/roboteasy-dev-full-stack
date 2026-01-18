package com.rochaherminio.chat_backend.domain.auth.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.rochaherminio.chat_backend.domain.auth.dto.LoginRequest;
import com.rochaherminio.chat_backend.domain.auth.dto.LoginResponse;
import com.rochaherminio.chat_backend.domain.auth.dto.RegisterRequest;
import com.rochaherminio.chat_backend.domain.user.model.User;
import com.rochaherminio.chat_backend.domain.user.repository.UserRepository;
import com.rochaherminio.chat_backend.exception.auth.UserAlreadyExistsException;
import com.rochaherminio.chat_backend.exception.auth.UserOrPasswordInvalidException;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final TokenService tokenService;

    public LoginResponse login(LoginRequest request) {
        User user = userRepository.findByUsername(request.username())
                .orElseThrow(() -> new UserOrPasswordInvalidException("User or password invalid"));

        if (!passwordEncoder.matches(request.password(), user.getPassword())) {
            throw new UserOrPasswordInvalidException("User or password invalid");
        }

        String token = tokenService.generateToken(user);
        return new LoginResponse(user.getId(), user.getUsername(), token);
    }

    public LoginResponse register(RegisterRequest request) {
        if (userRepository.existsByUsername(request.username())) {
            throw new UserAlreadyExistsException("User already exists");
        }

        User user = User.builder()
                .username(request.username())
                .password(passwordEncoder.encode(request.password()))
                .online(false)
                .build();

        userRepository.save(user);

        String token = tokenService.generateToken(user);
        return new LoginResponse(user.getId(), user.getUsername(), token);
    }
}
