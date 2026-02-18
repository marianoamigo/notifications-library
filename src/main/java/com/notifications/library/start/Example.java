package com.notifications.library.start;

import com.notifications.library.application.config.NotificationConfig;
import com.notifications.library.application.services.NotificationSender;
import com.notifications.library.application.usecases.AsyncNotificationSender;
import com.notifications.library.domain.model.EmailNotification;
import com.notifications.library.domain.model.Notification;
import com.notifications.library.domain.model.SmsNotification;
import com.notifications.library.domain.result.NotificationResult;

import java.util.List;

public class Example {
    public static void main(String[] args) {
        NotificationSender sender = NotificationConfig.builder()
                .withEmail(notification ->
                        NotificationResult.sent("EMAIL","email-id"))
                .withPush(notification ->
                        NotificationResult.sent("SMS", "sms-id-456"))
                .withSms(notification ->
                        NotificationResult.sent("PUSH", "push-id-789"))
                .buildSender();

        AsyncNotificationSender asyncSender =
                new AsyncNotificationSender(sender);

        NotificationResult syncResult = sender.send(
                new EmailNotification("example@mail.com", "Hello", "Sync message")
        );

        System.out.println("Sync result = "+ syncResult.toString());

        asyncSender.sendAsync(
                new SmsNotification("+541234567890", "Async message")
        ).thenAccept(result ->
                System.out.println("Async single result: " + result)
        ).join();

        List<Notification> notifications = List.of(
                new EmailNotification("user@mail.com", "Batch1", "ok"),
                new EmailNotification("invalid-email", "Batch2", "fail"),
                new SmsNotification("+541234567890", "Batch3")
        );

        List<NotificationResult> results =
                asyncSender.sendAllAsync(notifications).join();

        results.forEach(r ->
                System.out.println("Batch result: " + r)
        );

        asyncSender.shutdown();
    }
}
