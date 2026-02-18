package com.notifications.library.domain.model;

public sealed interface Notification permits EmailNotification, SmsNotification, PushNotification {
    String recipient();
    String message();
}
