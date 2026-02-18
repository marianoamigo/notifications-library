package com.notifications.library.application.validators;

import com.notifications.library.domain.exceptions.NotificationValidationException;
import com.notifications.library.domain.model.PushNotification;

import java.util.regex.Pattern;

public class PushValidator {

    private static final Pattern PUSH_REGEX = Pattern.compile("^[a-zA-Z0-9\\-_:\\.]{10,20}$");

    public void validate(PushNotification notification){
        if (notification.recipient() == null || !PUSH_REGEX.matcher(notification.recipient()).matches()){
            throw new NotificationValidationException("Invalid token recipient format");
        }
        if (notification.title() == null || notification.title().isBlank()) {
            throw new NotificationValidationException("Title cannot be empty");
        }
        if (notification.message() == null || notification.message().isBlank()) {
            throw new NotificationValidationException("Push cannot be empty");
        }
    }
}
