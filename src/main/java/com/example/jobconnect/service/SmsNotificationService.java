package com.example.jobconnect.service;

import com.example.jobconnect.entity.SmsNotification;
import java.util.List;

public interface SmsNotificationService {

    // ✅ 1. Send and save an SMS notification
    SmsNotification sendSms(SmsNotification sms);

    // ✅ 2. Get all SMS notifications
    List<SmsNotification> getAllNotifications();

    // ✅ 3. Get a specific SMS by ID
    SmsNotification getSmsById(Long id);

    // ✅ 4. Get all SMS notifications for a specific phone number
    List<SmsNotification> getNotificationsByPhoneNumber(String phoneNumber);

    // ✅ 5. Delete an SMS by ID
    void deleteNotification(Long id);
}


