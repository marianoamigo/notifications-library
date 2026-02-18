package com.notifications.library.application.config;


import com.notifications.library.application.channels.EmailChannel;
import com.notifications.library.application.channels.PushChannel;
import com.notifications.library.application.channels.SmsChannel;
import com.notifications.library.application.ports.EmailProvider;
import com.notifications.library.application.ports.PushProvider;
import com.notifications.library.application.ports.SmsProvider;
import com.notifications.library.application.services.NotificationSender;
import com.notifications.library.application.usecases.SyncNotificationSender;
import com.notifications.library.application.validators.EmailValidator;
import com.notifications.library.application.validators.PushValidator;
import com.notifications.library.application.validators.SmsValidator;
import com.notifications.library.domain.model.EmailNotification;
import com.notifications.library.domain.model.PushNotification;
import com.notifications.library.domain.model.SmsNotification;

public class NotificationConfig {
    private final ChannelsRegistry registry = new ChannelsRegistry();

    private NotificationConfig() {}

    public static NotificationConfig builder(){
        return new NotificationConfig();
    }

    public NotificationConfig withEmail(EmailProvider provider){
        registry.register(
                EmailNotification.class,
                new EmailChannel(provider, new EmailValidator()));
        return this;
    }

    public NotificationConfig withPush(PushProvider provider){
        registry.register(
                PushNotification.class,
                new PushChannel(provider, new PushValidator()));
        return this;
    }

    public NotificationConfig withSms(SmsProvider provider){
        registry.register(
                SmsNotification.class,
                new SmsChannel(provider, new SmsValidator()));
        return this;
    }

    public NotificationSender buildSender(){
        return new SyncNotificationSender(registry);
    }
}
