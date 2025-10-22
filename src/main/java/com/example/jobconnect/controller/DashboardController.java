package com.example.jobconnect.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/")
public class DashboardController {

    // ✅ Home page (redirect to dashboard)
    @GetMapping
    public String homeRedirect() {
        return "redirect:/dashboard";
    }

    // ✅ Main Dashboard Page
    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("title", "JobConnect Dashboard");
        return "dashboard"; // maps to templates/dashboard.html
    }
}

