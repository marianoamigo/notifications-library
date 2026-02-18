package com.notifications.library.application.config;

import com.notifications.library.application.ports.NotificationChannel;
import com.notifications.library.domain.model.Notification;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class ChannelsRegistry {

    private final Map<Class<? extends Notification>, NotificationChannel<?>> channels = new HashMap<>();

    public void register(Class<? extends Notification> type, NotificationChannel<?> channel) {
        if(channels.containsKey(type)){
            throw new IllegalStateException("Channel already registered");
        }
        channels.put(type, channel);
    }

    @SuppressWarnings("unchecked")
    public <T extends Notification> Optional<NotificationChannel<T>> resolve(Class<? extends Notification> type){
        return Optional.ofNullable((NotificationChannel<T>) channels.get(type));
    }
}
