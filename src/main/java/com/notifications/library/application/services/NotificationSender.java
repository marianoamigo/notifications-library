package com.notifications.library.application.services;

import com.notifications.library.domain.model.Notification;
import com.notifications.library.domain.result.NotificationResult;

public interface NotificationSender {
    NotificationResult send (Notification notification);
}
