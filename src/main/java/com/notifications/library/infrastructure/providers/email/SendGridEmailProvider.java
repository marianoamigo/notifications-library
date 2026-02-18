package com.notifications.library.infrastructure.providers.email;

import com.notifications.library.application.ports.EmailProvider;
import com.notifications.library.domain.model.EmailNotification;
import com.notifications.library.domain.result.NotificationResult;
import java.util.UUID;

public class SendGridEmailProvider implements EmailProvider {
    /**
     * send method is the implementation of the Provider interface's method.
     * @param notification receives an EmailNotification from de EmailChannel
     * @return NotificationResult, in this casi is simulated, so it always will be a success case.
     * But in a real implementation here the library would catch the provider exceptions
     * and return a NotificationResult.failure.
     */
    @Override
    public NotificationResult send(EmailNotification notification) {
        return NotificationResult.sent("SendGrid",UUID.randomUUID().toString());
    }
}
