package com.onlineedu.observer;

import com.onlineedu.core.interfaces.INotificationSubscriber;
import com.onlineedu.core.models.NotificationEvent;

public class InAppSubscriber implements INotificationSubscriber {
    private final String userId;
    public InAppSubscriber(String userId) { this.userId = userId; }

    @Override
    public void onNotify(NotificationEvent event) {
        System.out.println("[InApp user=" + userId + "] New event: " + event.getType());
    }
}