package com.notifications.library.application.validators;

import com.notifications.library.application.channels.EmailChannel;
import com.notifications.library.application.ports.EmailProvider;
import com.notifications.library.domain.exceptions.NotificationValidationException;
import com.notifications.library.domain.model.EmailNotification;
import com.notifications.library.domain.result.NotificationResult;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class EmailChannelTest {
    @Test
    void emailSuccess(){
        EmailProvider provider = notification -> NotificationResult.sent("EMAIL", "id test");
        EmailChannel channel = new EmailChannel(provider, new EmailValidator());

        NotificationResult result = channel.send(
                new EmailNotification("user@mail.com","subjetc","message")
        );
        assertTrue(result.isSuccess());
    }

    @Test
    void emailValidationFails() {
        EmailProvider provider = notification -> NotificationResult.sent("EMAIL", "id test");
        EmailChannel channel = new EmailChannel(provider, new EmailValidator());

        NotificationValidationException ex = assertThrows(
                NotificationValidationException.class,
                ()-> channel.send(
                        new EmailNotification("invalid-email","","")
                )
        );

        assertEquals("Invalid email format for recipient", ex.getMessage());
    }
}
