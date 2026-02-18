package com.notifications.library.infrastructure.providers.push;

import com.notifications.library.application.ports.PushProvider;
import com.notifications.library.domain.model.PushNotification;
import com.notifications.library.domain.result.NotificationResult;

import java.util.UUID;

public class FirebasePushProvider implements PushProvider {
    @Override
    public NotificationResult send(PushNotification notification) {
        return NotificationResult.sent("FIREBASE CLOUD MESSAGING", UUID.randomUUID().toString());
    }
}
