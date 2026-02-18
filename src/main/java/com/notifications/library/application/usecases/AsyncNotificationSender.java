package com.notifications.library.application.usecases;

import com.notifications.library.application.services.NotificationAsyncSender;
import com.notifications.library.application.services.NotificationSender;
import com.notifications.library.domain.model.Notification;
import com.notifications.library.domain.result.NotificationResult;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class AsyncNotificationSender implements NotificationAsyncSender {

    private final NotificationSender sender;
    private final ExecutorService executor = Executors.newFixedThreadPool(2);

    public AsyncNotificationSender(NotificationSender sender) {
        this.sender = sender;
    }

    @Override
    public CompletableFuture<NotificationResult> sendAsync(Notification notification) {
        return CompletableFuture.supplyAsync(
                () -> sender.send(notification), executor
        );
    }

    @Override
    public CompletableFuture<List<NotificationResult>> sendAllAsync(List<Notification> notifications){
        List<CompletableFuture<NotificationResult>> futures =
                notifications.stream()
                        .map(notification ->
                                sendAsync(notification)
                        .exceptionally(ex ->
                                NotificationResult.failure("ASYNC",
                                        "Failed for notification: +" + notification.getClass().getSimpleName()
                                        +"-" + ex.getMessage())))
                        .toList();
        return CompletableFuture.allOf(futures
                .toArray(new CompletableFuture[0])
        ).thenApply(
                v -> futures.stream()
                                .map(CompletableFuture::join)
                                .toList()
        );
    }

    public void shutdown(){
        executor.shutdown();
    }
}
