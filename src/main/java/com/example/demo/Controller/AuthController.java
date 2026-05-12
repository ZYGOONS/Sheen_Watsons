package com.example.demo.Controller;

import com.example.demo.Model.User;
import com.example.demo.Service.AuthService;
import com.example.demo.Service.SessionService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Optional;

@Controller
public class AuthController {

    private final AuthService authService;
    private final SessionService sessionService;

    public AuthController(AuthService authService, SessionService sessionService) {
        this.authService = authService;
        this.sessionService = sessionService;
    }

    @GetMapping("/signup")
    public String signupPage() {
        return "SignupPage";
    }

    @PostMapping("/signup")
    public String register(@RequestParam String firstName,
                           @RequestParam String lastName,
                           @RequestParam String emailAddress,
                           @RequestParam String phoneNumber,
                           @RequestParam String completeAddress,
                           @RequestParam String membershipType,
                           @RequestParam String password,
                           @RequestParam String confirmPassword,
                           HttpSession session,
                           RedirectAttributes redirectAttributes) {
        try {
            if (!password.equals(confirmPassword)) {
                throw new IllegalArgumentException("Password and confirm password do not match.");
            }

            User user = authService.register(firstName, lastName, emailAddress, phoneNumber,
                    completeAddress, membershipType, password);
            sessionService.loginUser(session, user);
            redirectAttributes.addFlashAttribute("success", "Account created successfully. You are now logged in.");
            return "redirect:/dashboard";
        } catch (IllegalArgumentException exception) {
            redirectAttributes.addFlashAttribute("error", exception.getMessage());
            return "redirect:/signup";
        }
    }

    @GetMapping("/login")
    public String loginPage() {
        return "Loginpage";
    }

    @PostMapping("/login")
    public String login(@RequestParam String emailOrPhone,
                        @RequestParam String password,
                        HttpSession session,
                        RedirectAttributes redirectAttributes) {
        Optional<User> userOptional = authService.login(emailOrPhone, password);

        if (userOptional.isEmpty()) {
            redirectAttributes.addFlashAttribute("error", "Invalid email/phone number or password.");
            return "redirect:/login";
        }

        sessionService.loginUser(session, userOptional.get());
        redirectAttributes.addFlashAttribute("success", "Welcome back, " + userOptional.get().getFirstName() + "!");
        return "redirect:/dashboard";
    }

    @PostMapping("/logout")
    public String logout(HttpSession session) {
        sessionService.logout(session);
        return "redirect:/login";
    }
}
