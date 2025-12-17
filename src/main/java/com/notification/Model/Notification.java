package com.notification.Model;

import com.notification.Enum.EventType;

import java.time.LocalDateTime;

public class Notification {

    public LocalDateTime timestamp;
    public String orderId;
    public EventType eventType;
    public String stakeHolderId;
    public String channel;
    public String message;

    public Notification(String orderId, EventType eventType, String stakeHolderId, String channel, String message) {
        this.timestamp = LocalDateTime.now();
        this.orderId = orderId;
        this.eventType = eventType;
        this.stakeHolderId = stakeHolderId;
        this.channel = channel;
        this.message = message;
    }

    @Override
    public String toString() {
        return String.format(
                "[%s][NOTIFICATION][ORDER-%s][%s][%s][%s] - %s",
                timestamp, orderId, eventType, stakeHolderId, channel, message
        );
    }
}
