package com.notifications.library.application.validators;

import com.notifications.library.domain.exceptions.NotificationValidationException;
import com.notifications.library.domain.model.SmsNotification;

import java.util.regex.Pattern;

public class SmsValidator {
    private static final Pattern SMS_REGEX= Pattern.compile("^\\+\\d{1,3}\\d{9,12}$");

    public void validate(SmsNotification notification){
        if (notification.recipient() == null || !SMS_REGEX.matcher(notification.recipient()).matches()){
            throw new NotificationValidationException("Invalid phone number format");
        }
        if (notification.message() == null || notification.message().isBlank()) {
            throw new NotificationValidationException("Sms body cannot be empty");
        }
    }
}
