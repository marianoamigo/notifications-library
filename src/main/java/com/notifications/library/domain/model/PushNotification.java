package com.notifications.library.domain.model;

public record PushNotification(
        String recipient,
        String title,
        String message

) implements Notification{

    /**
     * Constructor of PushNotification
     *
     * @param recipient is the device token
     * @param title
     * @param message
     *
     * Function trim() is used for standarization
     */
    public PushNotification {
        if(recipient != null) {recipient = recipient.trim();}
    }
    //recipient is the device token
}
