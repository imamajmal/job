package com.example.jobconnect.controller;

import com.example.jobconnect.entity.User;
import com.example.jobconnect.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequiredArgsConstructor
@RequestMapping("/users")
public class UserViewController {

    private final UserService userService;

    // View all users
    @GetMapping
    public String viewAllUsers(Model model) {
        List<User> users = userService.getAllUsers();
        model.addAttribute("users", users);
        return "user-list";
    }

    // Show register form
    @GetMapping("/register")
    public String showRegisterForm(Model model) {
        model.addAttribute("user", new User());
        return "user-register";
    }

    // Handle registration
    @PostMapping("/register")
    public String registerUser(@ModelAttribute("user") User user, Model model) {
        try {
            userService.registerUser(user);
            model.addAttribute("message", "Registered successfully!");
            return "register-success";
        } catch (RuntimeException e) {
            model.addAttribute("error", e.getMessage());
            return "user-register";
        }
    }

    // Show login form
    @GetMapping("/login")
    public String showLoginForm() {
        return "login";
    }

    // Handle login
    @PostMapping("/login")
    public String loginUser(@RequestParam String username,
                            @RequestParam String password,
                            Model model) {
        try {
            String message = userService.login(username, password);
            model.addAttribute("message", message);
            return "login-success";
        } catch (RuntimeException e) {
            model.addAttribute("error", "Invalid username or password!");
            return "login";
        }
    }
}



