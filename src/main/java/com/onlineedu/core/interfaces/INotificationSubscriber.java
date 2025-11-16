package com.onlineedu.core.interfaces;

import com.onlineedu.core.models.NotificationEvent;

public interface INotificationSubscriber {
    void onNotify(NotificationEvent event);
}