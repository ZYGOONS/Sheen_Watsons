package com.example.demo.Controller;

import com.example.demo.Model.User;
import com.example.demo.Service.CartService;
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
public class CartController {

    private final CartService cartService;
    private final SessionService sessionService;

    public CartController(CartService cartService, SessionService sessionService) {
        this.cartService = cartService;
        this.sessionService = sessionService;
    }

    @GetMapping("/cart")
    public String cart(HttpSession session, Model model) {
        Optional<User> userOptional = sessionService.getLoggedInUser(session);

        if (userOptional.isEmpty()) {
            return "redirect:/login";
        }

        User user = userOptional.get();
        model.addAttribute("cartItems", cartService.getCartItems(user));
        model.addAttribute("cartTotal", cartService.getCartTotal(user));
        return "Cart";
    }

    @PostMapping("/cart/add")
    public String addToCart(@RequestParam Long productId,
                            @RequestParam(defaultValue = "1") Integer quantity,
                            HttpSession session,
                            RedirectAttributes redirectAttributes) {
        Optional<User> userOptional = sessionService.getLoggedInUser(session);

        if (userOptional.isEmpty()) {
            redirectAttributes.addFlashAttribute("error", "Please log in first before adding items to your cart.");
            return "redirect:/login";
        }

        try {
            cartService.addToCart(userOptional.get(), productId, quantity);
            redirectAttributes.addFlashAttribute("success", "Item added to cart.");
        } catch (IllegalArgumentException exception) {
            redirectAttributes.addFlashAttribute("error", exception.getMessage());
        }

        return "redirect:/cart";
    }

    @PostMapping("/cart/update")
    public String updateCart(@RequestParam Long cartItemId,
                             @RequestParam Integer quantity,
                             HttpSession session,
                             RedirectAttributes redirectAttributes) {
        Optional<User> userOptional = sessionService.getLoggedInUser(session);

        if (userOptional.isEmpty()) {
            return "redirect:/login";
        }

        try {
            cartService.updateQuantity(userOptional.get(), cartItemId, quantity);
            redirectAttributes.addFlashAttribute("success", "Cart updated.");
        } catch (IllegalArgumentException exception) {
            redirectAttributes.addFlashAttribute("error", exception.getMessage());
        }

        return "redirect:/cart";
    }

    @PostMapping("/cart/remove")
    public String removeCartItem(@RequestParam Long cartItemId,
                                 HttpSession session,
                                 RedirectAttributes redirectAttributes) {
        Optional<User> userOptional = sessionService.getLoggedInUser(session);

        if (userOptional.isEmpty()) {
            return "redirect:/login";
        }

        try {
            cartService.removeItem(userOptional.get(), cartItemId);
            redirectAttributes.addFlashAttribute("success", "Item removed from cart.");
        } catch (IllegalArgumentException exception) {
            redirectAttributes.addFlashAttribute("error", exception.getMessage());
        }

        return "redirect:/cart";
    }
}
