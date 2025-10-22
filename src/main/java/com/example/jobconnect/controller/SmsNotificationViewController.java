package com.example.jobconnect.controller;

import com.example.jobconnect.entity.SmsNotification;
import com.example.jobconnect.service.SmsNotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequiredArgsConstructor
@RequestMapping("/sms")
public class SmsNotificationViewController {

    private final SmsNotificationService smsService;

    // ✅ View all SMS notifications (browser)
    @GetMapping
    public String viewAllSms(Model model) {
        model.addAttribute("notifications", smsService.getAllNotifications());
        return "sms-list"; // Points to templates/sms-list.html
    }

    // ✅ Show "Send SMS" form
    @GetMapping("/send")
    public String showForm(Model model) {
        model.addAttribute("sms", new SmsNotification());
        return "sms-form"; // Points to templates/sms-form.html
    }

    // ✅ Handle form submission
    @PostMapping("/send")
    public String sendSms(@ModelAttribute("sms") SmsNotification sms) {
        smsService.sendSms(sms);
        return "redirect:/sms"; // After sending, go back to list
    }
}


