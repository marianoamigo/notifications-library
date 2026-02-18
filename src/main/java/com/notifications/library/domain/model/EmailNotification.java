package com.notifications.library.domain.model;

public record EmailNotification(
    String recipient,
    String subject,
    String message

) implements Notification{
    public EmailNotification {
        if(recipient != null) {recipient = recipient.trim();}
    }
}
