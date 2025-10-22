package com.example.jobconnect.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "sms_notifications")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SmsNotification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String phoneNumber;       // receiver's phone number
    private String message;           // SMS content
    private String eventType;         // e.g., REGISTRATION, JOB_POST, JOB_APPLICATION
    private LocalDateTime sentTime;   // when SMS was sent
    private boolean success;          // true if SMS sent successfully
}

