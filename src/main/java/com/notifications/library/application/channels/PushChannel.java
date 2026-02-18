package com.notifications.library.application.channels;

import com.notifications.library.application.ports.NotificationChannel;
import com.notifications.library.application.ports.PushProvider;
import com.notifications.library.application.validators.PushValidator;
import com.notifications.library.domain.model.PushNotification;
import com.notifications.library.domain.result.NotificationResult;

public class PushChannel implements NotificationChannel<PushNotification> {

    private final PushProvider pushProvider;

    private final PushValidator pushValidator;

    public PushChannel(PushProvider pushProvider, PushValidator pushValidator) {
        this.pushProvider = pushProvider;
        this.pushValidator = pushValidator;
    }

    @Override
    public NotificationResult send(PushNotification notification) {
        pushValidator.validate(notification);
        return pushProvider.send(notification);
    }
}
