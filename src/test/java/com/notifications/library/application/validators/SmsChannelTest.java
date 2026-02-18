package com.notifications.library.application.validators;

import com.notifications.library.application.channels.SmsChannel;
import com.notifications.library.application.ports.SmsProvider;
import com.notifications.library.domain.exceptions.NotificationValidationException;
import com.notifications.library.domain.model.SmsNotification;
import com.notifications.library.domain.result.NotificationResult;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class SmsChannelTest {
    @Test
    void smsSuccess() {
        SmsProvider provider = notification -> NotificationResult.sent("SMS", "id test");
        SmsChannel channel = new SmsChannel(provider, new SmsValidator());

        NotificationResult result = channel.send(
                new SmsNotification("+51999999999", "message")
        );

        assertTrue(result.isSuccess());
    }

    @Test
    void smsValidationErrors() {
        SmsProvider provider = notification -> NotificationResult.sent("SMS", "id test");
        SmsChannel channel = new SmsChannel(provider, new SmsValidator());

        NotificationValidationException ex = assertThrows(
                NotificationValidationException.class,
                ()-> channel.send(
                        new SmsNotification("fake number","")
                )
        );

        assertEquals("Invalid phone number format", ex.getMessage());
    }
}

