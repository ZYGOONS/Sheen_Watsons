package com.example.demo.Controller;

import com.example.demo.Model.CustomerOrder;
import com.example.demo.Model.User;
import com.example.demo.Service.CartService;
import com.example.demo.Service.OrderService;
import com.example.demo.Service.SessionService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Optional;

@Controller
public class CheckoutController {

    private final SessionService sessionService;
    private final CartService cartService;
    private final OrderService orderService;

    public CheckoutController(SessionService sessionService, CartService cartService, OrderService orderService) {
        this.sessionService = sessionService;
        this.cartService = cartService;
        this.orderService = orderService;
    }

    @GetMapping("/checkout")
    public String checkoutPage(HttpSession session, Model model) {
        Optional<User> userOptional = sessionService.getLoggedInUser(session);

        if (userOptional.isEmpty()) {
            return "redirect:/login";
        }

        User user = userOptional.get();
        model.addAttribute("cartItems", cartService.getCartItems(user));
        model.addAttribute("cartTotal", cartService.getCartTotal(user));
        return "Checkout";
    }

    @PostMapping("/checkout")
    public String checkout(@RequestParam String deliveryAddress,
                           @RequestParam String paymentMethod,
                           @RequestParam String fulfillmentOption,
                           @RequestParam String branchName,
                           HttpSession session,
                           RedirectAttributes redirectAttributes) {
        Optional<User> userOptional = sessionService.getLoggedInUser(session);

        if (userOptional.isEmpty()) {
            return "redirect:/login";
        }

        try {
            CustomerOrder order = orderService.checkout(userOptional.get(), deliveryAddress, paymentMethod, fulfillmentOption, branchName);
            redirectAttributes.addFlashAttribute("success", "Order placed successfully. Order #" + order.getOrderId());
            return "redirect:/orders";
        } catch (IllegalArgumentException exception) {
            redirectAttributes.addFlashAttribute("error", exception.getMessage());
            return "redirect:/checkout";
        }
    }

    @GetMapping("/orders")
    public String orders(HttpSession session, Model model) {
        Optional<User> userOptional = sessionService.getLoggedInUser(session);

        if (userOptional.isEmpty()) {
            return "redirect:/login";
        }

        model.addAttribute("orders", orderService.getOrders(userOptional.get()));
        return "Orders";
    }
}
