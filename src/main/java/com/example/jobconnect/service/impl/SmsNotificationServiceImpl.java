package com.example.jobconnect.service.impl;

import com.example.jobconnect.entity.SmsNotification;
import com.example.jobconnect.repository.SmsNotificationRepository;
import com.example.jobconnect.service.SmsNotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SmsNotificationServiceImpl implements SmsNotificationService {

    private final SmsNotificationRepository smsRepository;

    @Override
    public SmsNotification sendSms(SmsNotification sms) {
        sms.setSentTime(LocalDateTime.now());
        sms.setSuccess(true);
        return smsRepository.save(sms);
    }

    @Override
    public List<SmsNotification> getAllNotifications() {
        return smsRepository.findAll();
    }

    @Override
    public SmsNotification getSmsById(Long id) {
        return smsRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("SMS not found with ID: " + id));
    }

    @Override
    public List<SmsNotification> getNotificationsByPhoneNumber(String phoneNumber) {
        return smsRepository.findByPhoneNumber(phoneNumber);
    }

    @Override
    public void deleteNotification(Long id) {
        smsRepository.deleteById(id);
    }
}
