package com.example.demo.Controller;

import com.example.demo.Model.User;
import com.example.demo.Service.CartService;
import com.example.demo.Service.SessionService;
import jakarta.servlet.http.HttpSession;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

import java.util.Optional;

@ControllerAdvice
public class GlobalModelAdvice {

    private final SessionService sessionService;
    private final CartService cartService;

    public GlobalModelAdvice(SessionService sessionService, CartService cartService) {
        this.sessionService = sessionService;
        this.cartService = cartService;
    }

    @ModelAttribute("loggedInUser")
    public User loggedInUser(HttpSession session) {
        Optional<User> userOptional = sessionService.getLoggedInUser(session);
        return userOptional.orElse(null);
    }

    @ModelAttribute("cartCount")
    public long cartCount(HttpSession session) {
        Optional<User> userOptional = sessionService.getLoggedInUser(session);
        return userOptional.map(cartService::getCartCount).orElse(0L);
    }
}
