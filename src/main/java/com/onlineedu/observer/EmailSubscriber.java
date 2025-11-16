package com.onlineedu.observer;

import com.onlineedu.core.interfaces.INotificationSubscriber;
import com.onlineedu.core.models.NotificationEvent;

public class EmailSubscriber implements INotificationSubscriber {
    private final String email;
    public EmailSubscriber(String email) { this.email = email; }

    @Override
    public void onNotify(NotificationEvent event) {
        System.out.println("[Email to " + email + "] " + event.getType() + ": " + event.getPayload());
    }
}