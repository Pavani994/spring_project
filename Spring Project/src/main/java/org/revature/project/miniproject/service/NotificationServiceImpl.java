package org.revature.project.miniproject.service;

import org.revature.project.miniproject.entity.Notification;
import org.revature.project.miniproject.entity.User;
import org.revature.project.miniproject.enums.NotificationType;
import org.revature.project.miniproject.repository.NotificationRepository;
import org.revature.project.miniproject.service.NotificationService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class NotificationServiceImpl implements NotificationService {

    private final NotificationRepository notificationRepository;

    public NotificationServiceImpl(NotificationRepository notificationRepository) {
        this.notificationRepository = notificationRepository;
    }

    @Override
    public void createNotification(User user,
                                   String message,
                                   NotificationType type) {

        System.out.println("🔔 NOTIFICATION SERVICE HIT");

        if (user == null || message == null || message.isBlank()) {
            return;
        }

        Notification notification = new Notification();
        notification.setUser(user);
        notification.setMessage(message);
        notification.setType(type);
        notification.setCreatedAt(LocalDateTime.now());

        notificationRepository.save(notification);
    }
}
