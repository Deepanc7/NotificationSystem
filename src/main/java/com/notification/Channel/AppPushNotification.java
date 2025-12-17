package com.notification.Channel;

import com.notification.Model.Notification;

public class AppPushNotification implements NotificationChannel {

    @Override
    public void send(Notification notification) {
        System.out.println(notification);
    }

    @Override
    public String getChannelName() {
        return "APP PUSH";
    }
}

