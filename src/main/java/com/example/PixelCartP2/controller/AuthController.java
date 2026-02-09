package com.example.PixelCartP2.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.PixelCartP2.model.User;
import com.example.PixelCartP2.service.UserService;

@Controller
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    // Show sign-in page
    @GetMapping("/signin")
    public String showSignInPage() {
        return "signin"; // templates/signin.html
    }

    // Show sign-up page
    @GetMapping("/signup")
    public String showSignUpPage(Model model) {
        model.addAttribute("user", new User());
        return "signup"; // templates/signup.html
    }

    // Handle user registration
    @PostMapping("/register")
    public String registerUser(@ModelAttribute User user, Model model) {
        // Check if username already exists
        if (userService.userExists(user.getName())) {
            model.addAttribute("error", "Username already exists");
            model.addAttribute("user", user);
            return "signup";
        }

        // Register user with encrypted password
        userService.registerUser(user);

        // Redirect to sign-in page after successful registration
        return "redirect:/signin?registered";
    }
}
