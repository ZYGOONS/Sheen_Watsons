package com.example.demo.Service;

import com.example.demo.Model.User;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class SessionService {

    private final AuthService authService;

    public SessionService(AuthService authService) {
        this.authService = authService;
    }

    public void loginUser(HttpSession session, User user) {
        session.setAttribute("loggedInUserId", user.getUserId());
    }

    public Optional<User> getLoggedInUser(HttpSession session) {
        Object userIdObject = session.getAttribute("loggedInUserId");

        if (userIdObject == null) {
            return Optional.empty();
        }

        Long userId;
        if (userIdObject instanceof Long) {
            userId = (Long) userIdObject;
        } else {
            userId = Long.valueOf(userIdObject.toString());
        }

        return authService.findById(userId);
    }

    public boolean isLoggedIn(HttpSession session) {
        return getLoggedInUser(session).isPresent();
    }

    public void logout(HttpSession session) {
        session.invalidate();
    }
}
