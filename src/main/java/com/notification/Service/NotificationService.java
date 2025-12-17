package com.notification.Service;

import com.notification.Channel.NotificationChannel;
import com.notification.Model.Notification;
import com.notification.Model.OrderEvent;
import com.notification.Subscription.Subscription;

import java.util.List;

public class NotificationService {

    public void notifyUsers(OrderEvent event, List<Subscription> subscriptions) {

        for (Subscription sub : subscriptions) {
            for (NotificationChannel channel : sub.channels) {

                Notification notification =
                        new Notification(
                                event.orderId,
                                event.eventType,
                                sub.stakeHolder.id,
                                channel.getChannelName(),
                                event.message
                        );

                channel.send(notification);
            }
        }
    }
}

