package com.notification.Subscription;

import com.notification.Channel.DefaultChannelFactory;
import com.notification.Channel.NotificationChannel;
import com.notification.Enum.EventType;
import com.notification.Model.StakeHolder;

import java.util.HashSet;
import java.util.Set;

public class Subscription {
    public StakeHolder stakeHolder;
    public EventType eventType;
    public Set<NotificationChannel> channels = new HashSet<>();

    public Subscription(StakeHolder stakeholder, EventType eventType) {
        this.stakeHolder = stakeholder;
        this.eventType = eventType;

        NotificationChannel defaultChannel =
                DefaultChannelFactory.getDefaultChannel(stakeholder.type);
        channels.add(defaultChannel);
    }

    public void addChannel(NotificationChannel channel) {
        for (NotificationChannel ch : channels) {
            if (ch.getChannelName().equals(channel.getChannelName())) {
                return;
            }
        }
        channels.add(channel);
    }


    public void removeChannel(NotificationChannel channel) {
        channels.remove(channel);
    }
}
