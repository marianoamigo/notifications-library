package com.notifications.library.application.usecases;

import com.notifications.library.application.ports.NotificationChannel;
import com.notifications.library.application.config.ChannelsRegistry;
import com.notifications.library.application.services.NotificationSender;
import com.notifications.library.domain.exceptions.NotificationValidationException;
import com.notifications.library.domain.model.Notification;
import com.notifications.library.domain.result.NotificationResult;

public class SyncNotificationSender implements NotificationSender {
    private final ChannelsRegistry registry;

    public SyncNotificationSender(ChannelsRegistry registry){
        this.registry = registry;
    }

    @Override
    public NotificationResult send(Notification notification) {
        NotificationChannel<Notification> channel = registry
                .resolve(notification.getClass())
                .orElseThrow(() -> new NotificationValidationException("Invalid notificaction")
                );
        return channel.send(notification);
    }
}
