package com.ecommerce.notification_service.kafka;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.ecommerce.notification_service.dto.OrderEvent;
import com.ecommerce.notification_service.entity.Notification;
import com.ecommerce.notification_service.service.NotificationService;

@Service
public class NotificationConsumer {

    private final NotificationService notificationService;

    public NotificationConsumer(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @KafkaListener(
            topics = "order-topic")
    public void consume(OrderEvent event) {

        Notification notification = new Notification();
        System.out.println("event.getOrderId()->"+event.getOrderId());
        System.out.println("event.getProductName()->"+event.getProductName());
        notification.setMessage(
                "Order " + event.getOrderId()
                + " placed for "
                + event.getProductName());

        notificationService.createNotification(notification);

        System.out.println("Message consumed: " + event);
    }
}