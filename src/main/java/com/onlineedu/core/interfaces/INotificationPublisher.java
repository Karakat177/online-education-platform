package com.onlineedu.core.interfaces;

import com.onlineedu.core.models.NotificationEvent;

public interface INotificationPublisher {
    void subscribe(INotificationSubscriber s);
    void unsubscribe(INotificationSubscriber s);
    void publish(NotificationEvent e);
}
