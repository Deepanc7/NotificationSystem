package com.notification.Subscription;

import com.notification.Enum.EventType;
import com.notification.Model.Order;
import com.notification.Model.StakeHolder;

import java.util.ArrayList;
import java.util.List;

public class SubscriptionManager {

    private final List<Subscription> subscriptions = new ArrayList<>();

    public void subscribe(Subscription subscription) {
        subscriptions.add(subscription);
    }

    public void unsubscribe(Subscription subscription) {
        subscriptions.remove(subscription);
    }

    public List<Subscription> getSubscribers(EventType eventType, Order order) {
        List<Subscription> result = new ArrayList<>();

        for (Subscription sub : subscriptions) {
            if (sub.eventType == eventType &&
                    isLinked(sub.stakeHolder, order)) {
                result.add(sub);
            }
        }
        return result;
    }

    private boolean isLinked(StakeHolder stakeholder, Order order) {
        return stakeholder.id.equals(order.customer.id)
                || stakeholder.id.equals(order.seller.id)
                || stakeholder.id.equals(order.deliveryPartner.id);
    }
}

