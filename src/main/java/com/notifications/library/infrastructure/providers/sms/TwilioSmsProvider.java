package com.notifications.library.infrastructure.providers.sms;

import com.notifications.library.application.ports.SmsProvider;
import com.notifications.library.domain.model.SmsNotification;
import com.notifications.library.domain.result.NotificationResult;

import java.util.UUID;

public class TwilioSmsProvider implements SmsProvider {
    @Override
    public NotificationResult send(SmsNotification notification) {
        return NotificationResult.sent("TWILIO", UUID.randomUUID().toString());
    }
}
