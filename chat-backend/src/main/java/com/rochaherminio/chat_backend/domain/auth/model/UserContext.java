package com.rochaherminio.chat_backend.domain.auth.model;

import java.security.Principal;
import com.rochaherminio.chat_backend.domain.user.model.User;
import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class UserContext implements Principal {
    private final User user;

    @Override
    public String getName() {
        return String.valueOf(user.getId());
    }
}
