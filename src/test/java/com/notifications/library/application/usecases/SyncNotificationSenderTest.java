package com.notifications.library.application.usecases;

import com.notifications.library.application.ports.NotificationChannel;
import com.notifications.library.application.config.ChannelsRegistry;
import com.notifications.library.domain.model.PushNotification;
import com.notifications.library.domain.result.NotificationResult;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class SyncNotificationSenderTest {
    @Test
    void sendPushSuccess(){
        ChannelsRegistry registry = new ChannelsRegistry();

        NotificationChannel<PushNotification> pushChannel =
                notification -> NotificationResult.sent("PUSH","Test id");
        registry.register(PushNotification.class,pushChannel);

        SyncNotificationSender sender = new SyncNotificationSender(registry);

        NotificationResult result = sender.send(
                new PushNotification("1234567890","title","message")
        );
        assertTrue(result.isSuccess());
    }
}
