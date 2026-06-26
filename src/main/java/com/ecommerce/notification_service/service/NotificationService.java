package com.ecommerce.notification_service.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.ecommerce.notification_service.entity.Notification;
import com.ecommerce.notification_service.repository.NotificationRepository;

@Service
public class NotificationService {

    private final NotificationRepository repository;

    public NotificationService(NotificationRepository repository) {
        this.repository = repository;
    }

    public Notification createNotification(Notification notification) {

        notification.setCreatedAt(LocalDateTime.now());

        if (notification.getStatus() == null) {
            notification.setStatus("PENDING");
        }

        return repository.save(notification);
    }

    public List<Notification> getAllNotifications() {
        return repository.findAll();
    }

    public Notification getNotificationById(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Notification not found"));
    }

    public Notification updateNotification(Long id,
                                           Notification updatedNotification) {

        Notification notification = getNotificationById(id);

        notification.setEmail(updatedNotification.getEmail());
        notification.setMessage(updatedNotification.getMessage());
        notification.setStatus(updatedNotification.getStatus());

        return repository.save(notification);
    }

    public void deleteNotification(Long id) {
        repository.deleteById(id);
    }
}