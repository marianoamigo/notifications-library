package com.notifications.library.application.ports;

import com.notifications.library.domain.model.EmailNotification;
import com.notifications.library.domain.result.NotificationResult;

public interface EmailProvider {
    NotificationResult send(EmailNotification notification);
}
