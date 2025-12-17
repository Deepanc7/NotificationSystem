package com.notification;

import com.notification.Channel.AppPushNotification;
import com.notification.Channel.EmailNotification;
import com.notification.Channel.SMSNotification;
import com.notification.Enum.EventType;
import com.notification.Enum.StakeHolderType;
import com.notification.Model.Order;
import com.notification.Model.OrderEvent;
import com.notification.Model.StakeHolder;
import com.notification.Service.EventManager;
import com.notification.Service.NotificationService;
import com.notification.Subscription.Subscription;
import com.notification.Subscription.SubscriptionManager;

public class NotficationSystem {
    public static void main(String[] args) {

        System.out.println("\n--- DEFAULT EVENTS ---\n");

        StakeHolder customer =
                new StakeHolder("CUSTOMER-C0", StakeHolderType.CUSTOMER);
        StakeHolder seller =
                new StakeHolder("SELLER-S0", StakeHolderType.SELLER);
        StakeHolder delivery =
                new StakeHolder("DELIVERYPARTNER-D0", StakeHolderType.DELIVERYPARTNER);

        Order order =
                new Order("1000", customer, seller, delivery);

        SubscriptionManager subscriptionManager = new SubscriptionManager();
        NotificationService notificationService = new NotificationService();
        EventManager eventManager =
                new EventManager(subscriptionManager, notificationService);

        Subscription cCreated =
                new Subscription(customer, EventType.ORDERPLACED);

        Subscription cDelivered =
                new Subscription(customer, EventType.ORDERDELIVERED);

        Subscription sCreated =
                new Subscription(seller, EventType.ORDERPLACED);

        Subscription dShipped =
                new Subscription(delivery, EventType.ORDERSHIPPED);

        subscriptionManager.subscribe(cCreated);
        subscriptionManager.subscribe(cDelivered);
        subscriptionManager.subscribe(sCreated);
        subscriptionManager.subscribe(dShipped);

        eventManager.publish(
                new OrderEvent(
                        EventType.ORDERPLACED,
                        "1000", "C0", "S0", "D0",
                        "Order placed"
                ),
                order
        );

        eventManager.publish(
                new OrderEvent(
                        EventType.ORDERSHIPPED,
                        "1000", "C0", "S0", "D0",
                        "Order shipped"
                ),
                order
        );

        eventManager.publish(
                new OrderEvent(
                        EventType.ORDERDELIVERED,
                        "1000", "C0", "S0", "D0",
                        "Order delivered"
                ),
                order
        );

        System.out.println("\n--- MODIFIED CHANNELS ---\n");

        StakeHolder customer1 =
                new StakeHolder("CUSTOMER-C1", StakeHolderType.CUSTOMER);
        StakeHolder seller1 =
                new StakeHolder("SELLER-S1", StakeHolderType.SELLER);
        StakeHolder delivery1 =
                new StakeHolder("DELIVERYPARTNER-D1", StakeHolderType.DELIVERYPARTNER);

        Order order1 =
                new Order("1001", customer1, seller1, delivery1);

        Subscription cCreated1 =
                new Subscription(customer1, EventType.ORDERPLACED);
        cCreated1.addChannel(new EmailNotification());
        cCreated1.addChannel(new AppPushNotification());

        Subscription cDelivered1 =
                new Subscription(customer1, EventType.ORDERDELIVERED);
        cDelivered1.addChannel(new EmailNotification());

        Subscription sCreated1 =
                new Subscription(seller1, EventType.ORDERPLACED);
        sCreated1.addChannel(new SMSNotification());

        Subscription dShipped1 =
                new Subscription(delivery1, EventType.ORDERSHIPPED);
        dShipped1.addChannel(new EmailNotification());

        subscriptionManager.subscribe(cCreated1);
        subscriptionManager.subscribe(cDelivered1);
        subscriptionManager.subscribe(sCreated1);
        subscriptionManager.subscribe(dShipped1);

        eventManager.publish(
                new OrderEvent(
                        EventType.ORDERPLACED,
                        "1001", "C1", "S1", "D1",
                        "Order placed"
                ),
                order1
        );

        eventManager.publish(
                new OrderEvent(
                        EventType.ORDERSHIPPED,
                        "1001", "C1", "S1", "D1",
                        "Order shipped"
                ),
                order1
        );

        eventManager.publish(
                new OrderEvent(
                        EventType.ORDERDELIVERED,
                        "1001", "C1", "S1", "D1",
                        "Order delivered"
                ),
                order1
        );

        System.out.println("\n--- REPLAY EVENTS ---\n");
        eventManager.replay("1000", order);
    }
}
