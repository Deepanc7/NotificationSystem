package com.notification.Model;

import com.notification.Enum.EventType;

public class OrderEvent {

    public EventType eventType;
    public String orderId;
    public String customerId;
    public String sellerId;
    public String deliveryPartnerId;
    public String message;

    public OrderEvent(EventType eventType, String orderId, String customerId, String sellerId, String deliveryPartnerId, String message) {
        this.eventType = eventType;
        this.orderId = orderId;
        this.customerId = customerId;
        this.sellerId = sellerId;
        this.deliveryPartnerId = deliveryPartnerId;
        this.message = message;
    }
}
