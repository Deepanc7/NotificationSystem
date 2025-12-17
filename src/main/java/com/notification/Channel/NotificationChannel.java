package com.notification.Channel;

import com.notification.Model.Notification;

public interface NotificationChannel {
    void send(Notification notification);
    String getChannelName();
}

