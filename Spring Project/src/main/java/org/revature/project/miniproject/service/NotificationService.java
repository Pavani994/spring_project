package org.revature.project.miniproject.service;

import org.revature.project.miniproject.entity.User;
import org.revature.project.miniproject.enums.NotificationType;

public interface NotificationService {

    void createNotification(User user,
                            String message,
                            NotificationType type);
}
