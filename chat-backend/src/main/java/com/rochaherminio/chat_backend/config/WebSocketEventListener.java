package com.rochaherminio.chat_backend.config;

import com.rochaherminio.chat_backend.domain.auth.model.UserContext;
import com.rochaherminio.chat_backend.domain.user.service.UserService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.messaging.simp.stomp.StompHeaderAccessor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.messaging.SessionDisconnectEvent;
import org.springframework.web.socket.messaging.SessionSubscribeEvent;

@Component
@RequiredArgsConstructor
@Slf4j
public class WebSocketEventListener {

    private final UserService userService;

    @EventListener
    public void handleWebSocketSubscribeListener(SessionSubscribeEvent event) {
        StompHeaderAccessor headerAccessor = StompHeaderAccessor.wrap(event.getMessage());
        Authentication auth = (Authentication) headerAccessor.getUser();

        String destination = headerAccessor.getDestination();
        if (destination != null && destination.contains("/queue/messages")) {
            if (auth != null && auth.getPrincipal() instanceof UserContext principal) {
                userService.updateOnlineStatus(principal.getUser().getId(), true);
            }
        }
    }

    @EventListener
    public void handleWebSocketDisconnectListener(SessionDisconnectEvent event) {
        StompHeaderAccessor headerAccessor = StompHeaderAccessor.wrap(event.getMessage());
        Authentication auth = (Authentication) headerAccessor.getUser();

        if (auth != null && auth.getPrincipal() instanceof UserContext principal) {
            userService.updateOnlineStatus(principal.getUser().getId(), false);
        }
    }
}
