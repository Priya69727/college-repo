package com.platform.usermanagement.service;

import java.util.Optional;
import java.util.regex.Pattern;

import com.platform.usermanagement.model.User;
import com.platform.usermanagement.repository.UserRepository;

public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // Simple email validation
    private boolean isValidEmail(String email) {
        return Pattern.matches("^[A-Za-z0-9+_.-]+@(.+)$", email);
    }

    // Password validation
    private boolean isValidPassword(String password) {
        return password != null && password.length() >= 6;
    }

    public User register(User user) {

        if (!isValidEmail(user.getEmail()))
            throw new RuntimeException("Invalid email");

        if (!isValidPassword(user.getPassword()))
            throw new RuntimeException("Weak password");

        if (userRepository.findByEmail(user.getEmail()).isPresent())
            throw new RuntimeException("Email already exists");

        return userRepository.save(user);
    }

    public String login(String email, String password) {

        Optional<User> optionalUser = userRepository.findByEmail(email);

        if (optionalUser.isEmpty())
            throw new RuntimeException("User not found");

        User user = optionalUser.get();

        if (!user.getPassword().equals(password))
            throw new RuntimeException("Invalid credentials");

        return "Login successful as " + user.getRole();
    }
}
