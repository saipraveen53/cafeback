package com.example.warehouse.service;

import com.example.warehouse.entity.Notification;
import com.example.warehouse.repository.NotificationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;

@Service
public class NotificationService {

    @Autowired private NotificationRepository notificationRepository;

    public void sendNotification(Long userId, String message) {
        Notification n = new Notification();
        n.setRecipientUserId(userId);
        n.setMessage(message);
        n.setTimestamp(LocalDateTime.now());
        n.setRead(false); // Lombok "boolean isRead" కి setRead() క్రియేట్ చేస్తుంది
        notificationRepository.save(n);
    }
}