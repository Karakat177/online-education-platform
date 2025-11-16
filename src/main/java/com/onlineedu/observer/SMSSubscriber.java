package com.onlineedu.observer;

import com.onlineedu.core.interfaces.INotificationSubscriber;
import com.onlineedu.core.models.NotificationEvent;

public class SMSSubscriber implements INotificationSubscriber {
    private final String phone;
    public SMSSubscriber(String phone) { this.phone = phone; }

    @Override
    public void onNotify(NotificationEvent event) {
        System.out.println("[SMS to " + phone + "] " + event.getType());
    }
}