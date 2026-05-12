package com.example.demo.Service;

import com.example.demo.Model.User;
import com.example.demo.Repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {

    private final UserRepository userRepository;

    public AuthService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User register(String firstName, String lastName, String emailAddress, String phoneNumber,
                         String completeAddress, String membershipType, String password) {
        String normalizedEmail = emailAddress.trim().toLowerCase();
        String normalizedPhone = phoneNumber.trim();

        if (userRepository.existsByEmailAddress(normalizedEmail)) {
            throw new IllegalArgumentException("Email address already exists.");
        }

        if (userRepository.existsByPhoneNumber(normalizedPhone)) {
            throw new IllegalArgumentException("Phone number already exists.");
        }

        User user = new User(
                firstName.trim(),
                lastName.trim(),
                normalizedEmail,
                normalizedPhone,
                completeAddress.trim(),
                membershipType,
                password
        );

        return userRepository.save(user);
    }

    public Optional<User> login(String emailOrPhone, String password) {
        String loginInput = emailOrPhone.trim().toLowerCase();

        Optional<User> userOptional = userRepository.findByEmailAddress(loginInput);

        if (userOptional.isEmpty()) {
            userOptional = userRepository.findByPhoneNumber(emailOrPhone.trim());
        }

        if (userOptional.isPresent() && userOptional.get().getPassword().equals(password)) {
            return userOptional;
        }

        return Optional.empty();
    }

    public Optional<User> findById(Long userId) {
        return userRepository.findById(userId);
    }
}
