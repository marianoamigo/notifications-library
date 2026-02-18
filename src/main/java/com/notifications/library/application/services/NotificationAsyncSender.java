package com.notifications.library.application.services;

import com.notifications.library.domain.model.Notification;
import com.notifications.library.domain.result.NotificationResult;
import com.sun.nio.sctp.NotificationHandler;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public interface NotificationAsyncSender {
    CompletableFuture<NotificationResult> sendAsync(Notification notification);

    CompletableFuture<List<NotificationResult>> sendAllAsync(List<Notification> notifications);


}
