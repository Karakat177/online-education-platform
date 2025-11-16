package com.onlineedu.core.models;

public class NotificationEvent {
    public enum Type { COURSE_PUBLISHED, ENROLLED, PAYMENT_SUCCESS }

    private final Type type;
    private final String payload;

    public NotificationEvent(Type type, String payload) {
        this.type = type;
        this.payload = payload;
    }

    public Type getType() { return type; }
    public String getPayload() { return payload; }
}
