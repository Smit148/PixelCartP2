package com.example.PixelCartP2.service;

import java.util.List;
import java.util.Optional;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.PixelCartP2.model.User;
import com.example.PixelCartP2.repository.UserRepo;

@Service
public class UserService {

    private final UserRepo userRepo;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepo userRepo, PasswordEncoder passwordEncoder) {
        this.userRepo = userRepo;
        this.passwordEncoder = passwordEncoder;
    }

    // Get all users
    public List<User> getAllUsers() {
        return userRepo.findAll();
    }

    // Get user by ID
    public Optional<User> getUserById(Long id) {
        return userRepo.findById(id);
    }

    // Get user by username
    public Optional<User> getUserByName(String name) {
        return userRepo.findByName(name);
    }

    // Register new user with encrypted password
    public User registerUser(User user) {
        // Encrypt password before saving
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        // Set default role if not specified
        if (user.getRole() == null || user.getRole().isEmpty()) {
            user.setRole("USER");
        }

        return userRepo.save(user);
    }

    // Save or update user (for admin operations)
    public User saveUser(User user) {
        // If password is being updated, encode it
        if (user.getId() != null) {
            Optional<User> existingUser = userRepo.findById(user.getId());
            if (existingUser.isPresent()) {
                // Only encode if password has changed
                if (!existingUser.get().getPassword().equals(user.getPassword())) {
                    user.setPassword(passwordEncoder.encode(user.getPassword()));
                }
            }
        } else {
            // New user, encode password
            user.setPassword(passwordEncoder.encode(user.getPassword()));
        }

        return userRepo.save(user);
    }

    // Delete user by ID
    public void deleteUser(Long id) {
        userRepo.deleteById(id);
    }

    // Check if username exists
    public boolean userExists(String name) {
        return userRepo.findByName(name).isPresent();
    }
}
