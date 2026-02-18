package com.notifications.library.application.ports;

import com.notifications.library.domain.model.Notification;
import com.notifications.library.domain.result.NotificationResult;

public interface NotificationChannel<T extends Notification> {
    NotificationResult send(T notification);
}
