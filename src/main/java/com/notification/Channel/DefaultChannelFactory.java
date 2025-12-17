package com.notification.Channel;

import com.notification.Enum.StakeHolderType;

public class DefaultChannelFactory {

    public static NotificationChannel getDefaultChannel(StakeHolderType type) {

        switch (type) {
            case CUSTOMER:
                return new SMSNotification();
            case SELLER:
                return new EmailNotification();
            case DELIVERYPARTNER:
                return new AppPushNotification();
            default:
                throw new IllegalArgumentException("Unknown stakeholder type");
        }
    }
}
