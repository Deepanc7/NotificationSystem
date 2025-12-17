package com.notification.Model;

import com.notification.Enum.StakeHolderType;

public class Order {

    public String orderId;
    public StakeHolder customer;
    public StakeHolder seller;
    public StakeHolder deliveryPartner;

    public Order(String orderId, StakeHolder customer, StakeHolder seller, StakeHolder deliveryPartner) {
        this.orderId = orderId;
        this.customer = customer;
        this.seller = seller;
        this.deliveryPartner = deliveryPartner;
    }
}
