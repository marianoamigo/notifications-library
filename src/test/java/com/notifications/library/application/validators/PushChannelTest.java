package com.notifications.library.application.validators;

import com.notifications.library.application.channels.PushChannel;
import com.notifications.library.application.ports.PushProvider;
import com.notifications.library.domain.exceptions.NotificationValidationException;
import com.notifications.library.domain.model.EmailNotification;
import com.notifications.library.domain.model.PushNotification;
import com.notifications.library.domain.result.NotificationResult;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PushChannelTest {
    @Test
    void pushSuccess() {
        PushProvider provider = notification -> NotificationResult.sent("PUSH", "id test");
        PushChannel channel = new PushChannel(provider, new PushValidator());

        NotificationResult result = channel.send(
                new PushNotification("1234567890", "Hello", "content message")
        );

        assertTrue(result.isSuccess());
    }

    @Test
    void pushValidationErrors() {
        PushProvider provider = notification -> NotificationResult.sent("PUSH", "id test");
        PushChannel channel = new PushChannel(provider, new PushValidator());

        NotificationValidationException ex = assertThrows(
                NotificationValidationException.class,
                ()-> channel.send(
                        new PushNotification("failure","","")
                )
        );

        assertEquals("Invalid token recipient format", ex.getMessage());
    }
}

