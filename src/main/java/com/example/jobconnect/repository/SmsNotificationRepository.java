package com.example.jobconnect.repository;

import com.example.jobconnect.entity.SmsNotification;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SmsNotificationRepository extends JpaRepository<SmsNotification, Long> {
    List<SmsNotification> findByPhoneNumber(String phoneNumber);
}

