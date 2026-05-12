package com.example.demo.Controller;

import com.example.demo.Model.User;
import com.example.demo.Service.OrderService;
import com.example.demo.Service.SessionService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.Optional;

@Controller
public class DashboardController {

    private final SessionService sessionService;
    private final OrderService orderService;

    public DashboardController(SessionService sessionService, OrderService orderService) {
        this.sessionService = sessionService;
        this.orderService = orderService;
    }

    @GetMapping("/dashboard")
    public String dashboard(HttpSession session, Model model) {
        Optional<User> userOptional = sessionService.getLoggedInUser(session);

        if (userOptional.isEmpty()) {
            return "redirect:/login";
        }

        model.addAttribute("orders", orderService.getOrders(userOptional.get()));
        return "Dashboard";
    }
}
