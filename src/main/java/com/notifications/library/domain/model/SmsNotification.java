package com.notifications.library.domain.model;

public record SmsNotification(
        String recipient,
        String message
) implements Notification{
    /**
     * Constructor for SmsNotification
     *
     * @param recipient is the phone number
     *
     *  Function trim() is used for standarization
     *
     */
    public SmsNotification {
        if(recipient != null) {recipient = recipient.trim();}
    }
}
