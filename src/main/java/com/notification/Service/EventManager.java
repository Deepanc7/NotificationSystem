package com.notification.Service;

import com.notification.Model.Order;
import com.notification.Model.OrderEvent;
import com.notification.Subscription.Subscription;
import com.notification.Subscription.SubscriptionManager;

import java.util.*;

public class EventManager {

    private final SubscriptionManager subscriptionManager;
    private final NotificationService notificationService;
    private final Map<String, List<OrderEvent>> eventStore = new HashMap<>();

    public EventManager(SubscriptionManager subscriptionManager,
                        NotificationService notificationService) {
        this.subscriptionManager = subscriptionManager;
        this.notificationService = notificationService;
    }

    public void publish(OrderEvent event, Order order) {

        eventStore
                .computeIfAbsent(event.orderId, k -> new ArrayList<>())
                .add(event);

        List<Subscription> subscribers =
                subscriptionManager.getSubscribers(event.eventType, order);

        notificationService.notifyUsers(event, subscribers);
    }

    public void replay(String orderId, Order order) {
        List<OrderEvent> events = eventStore.get(orderId);
        if (events == null) return;

        for (OrderEvent event : events) {
            List<Subscription> subs =
                    subscriptionManager.getSubscribers(event.eventType, order);
            notificationService.notifyUsers(event, subs);
        }
    }
}

