package com.notifications.library.domain.exceptions;

public class NotificationValidationException extends RuntimeException{
    public NotificationValidationException(String message){
        super(message);
    }

}
