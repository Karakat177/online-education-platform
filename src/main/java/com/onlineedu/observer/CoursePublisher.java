package com.onlineedu.observer;

import com.onlineedu.core.interfaces.INotificationPublisher;
import com.onlineedu.core.interfaces.INotificationSubscriber;
import com.onlineedu.core.models.NotificationEvent;

import java.util.*;

public class CoursePublisher implements INotificationPublisher {
    private final List<INotificationSubscriber> subs = new ArrayList<>();

    @Override
    public void subscribe(INotificationSubscriber s) { subs.add(s); }

    @Override
    public void unsubscribe(INotificationSubscriber s) { subs.remove(s); }

    @Override
    public void publish(NotificationEvent e) {
        for (INotificationSubscriber s : new ArrayList<>(subs)) {
            try {
                s.onNotify(e);
            } catch (Exception ex) {
                System.err.println("Subscriber failed: " + ex.getMessage());
            }
        }
    }
}