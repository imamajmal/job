package com.example.jobconnect.controller;

import com.example.jobconnect.entity.SmsNotification;
import com.example.jobconnect.service.SmsNotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sms")
@RequiredArgsConstructor
public class SmsNotificationController {

    private final SmsNotificationService smsService;

    // ✅ Send new SMS
    @PostMapping("/send")
    public ResponseEntity<SmsNotification> sendSms(@RequestBody SmsNotification sms) {
        return ResponseEntity.ok(smsService.sendSms(sms));
    }

    // ✅ Get all SMS logs
    @GetMapping("/all")
    public ResponseEntity<List<SmsNotification>> getAllSms() {
        return ResponseEntity.ok(smsService.getAllNotifications()); // ✅ fixed method name
    }

    // ✅ Get SMS by phone number
    @GetMapping("/phone/{phoneNumber}")
    public ResponseEntity<List<SmsNotification>> getSmsByPhone(@PathVariable String phoneNumber) {
        return ResponseEntity.ok(smsService.getNotificationsByPhoneNumber(phoneNumber)); // ✅ fixed method name
    }

    // ✅ Get single SMS by ID
    @GetMapping("/{id}")
    public ResponseEntity<SmsNotification> getSmsById(@PathVariable Long id) {
        return ResponseEntity.ok(smsService.getSmsById(id));
    }

    // ✅ Delete SMS log
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteSms(@PathVariable Long id) {
        smsService.deleteNotification(id); // ✅ fixed method name
        return ResponseEntity.ok("SMS record deleted successfully!");
    }
}


