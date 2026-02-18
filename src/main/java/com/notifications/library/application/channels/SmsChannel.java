package com.notifications.library.application.channels;

import com.notifications.library.application.ports.NotificationChannel;
import com.notifications.library.application.ports.SmsProvider;
import com.notifications.library.application.validators.SmsValidator;
import com.notifications.library.domain.model.SmsNotification;
import com.notifications.library.domain.result.NotificationResult;

public class SmsChannel implements NotificationChannel<SmsNotification> {

    private final SmsProvider smsProvider;

    private final SmsValidator smsValidator;

    public SmsChannel(SmsProvider smsProvider, SmsValidator smsValidator) {
        this.smsProvider = smsProvider;
        this.smsValidator = smsValidator;
    }

    @Override
    public NotificationResult send(SmsNotification notification) {
        smsValidator.validate(notification);
        return smsProvider.send(notification);
    }
}
