package com.notifications.library.application.validators;

import com.notifications.library.domain.exceptions.NotificationValidationException;
import com.notifications.library.domain.model.EmailNotification;

import java.util.regex.Pattern;

public class EmailValidator {
    private static final Pattern EMAIL_REGEX = Pattern.compile("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$");

    public void validate(EmailNotification notification){
        if (notification.recipient() == null || !EMAIL_REGEX.matcher(notification.recipient()).matches()){
            throw new NotificationValidationException("Invalid email format for recipient");
        }
        if (notification.subject() == null || notification.subject().isBlank()) {
            throw new NotificationValidationException("Subject cannot be empty");
        }
        if (notification.message() == null || notification.message().isBlank()) {
            throw new NotificationValidationException("Email body cannot be empty");
        }
    }

}
