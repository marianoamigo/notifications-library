package com.notifications.library.application.channels;

import com.notifications.library.application.ports.EmailProvider;
import com.notifications.library.application.ports.NotificationChannel;
import com.notifications.library.application.validators.EmailValidator;
import com.notifications.library.domain.model.EmailNotification;
import com.notifications.library.domain.result.NotificationResult;

public class EmailChannel implements NotificationChannel<EmailNotification> {
    private final EmailProvider emailProvider;
    private final EmailValidator emailValidator;

    public EmailChannel (EmailProvider emailProvider,EmailValidator emailValidator){
        this.emailProvider= emailProvider;
        this.emailValidator=emailValidator;
    }
    @Override
    public NotificationResult send(EmailNotification notification) {
        emailValidator.validate(notification);
        return emailProvider.send(notification);
    }
}
