package com.notifications.library.application.config;

import com.notifications.library.application.services.NotificationSender;
import com.notifications.library.infrastructure.providers.email.SendGridEmailProvider;
import com.notifications.library.infrastructure.providers.push.FirebasePushProvider;
import com.notifications.library.infrastructure.providers.sms.TwilioSmsProvider;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

public class NotificationConfigSmokeTest {
    @Test
    void buildSenderSuccess() {
        NotificationSender sender = NotificationConfig.builder()
                .withEmail(new SendGridEmailProvider())
                .withSms(new TwilioSmsProvider())
                .withPush(new FirebasePushProvider())
                .buildSender();

        assertNotNull(sender);
    }
}
