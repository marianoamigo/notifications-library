package com.notifications.library.application.usecases;

import com.notifications.library.application.services.NotificationSender;
import com.notifications.library.domain.model.SmsNotification;
import com.notifications.library.domain.result.NotificationResult;
import org.junit.jupiter.api.Test;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class AsyncNotificationSenderTest {
    @Test
    void asyncSuccess(){
        NotificationSender sender = notification -> NotificationResult.sent("EMAIL","ID SUCCESS");
        ExecutorService executor = Executors.newSingleThreadExecutor();
        try {
            AsyncNotificationSender asyncSender = new AsyncNotificationSender(sender);
            NotificationResult result = asyncSender.sendAsync(new SmsNotification("+54123456789","message")).join();
            assertTrue(result.isSuccess());
        } finally {
            executor.shutdown();
        }
    }


}
