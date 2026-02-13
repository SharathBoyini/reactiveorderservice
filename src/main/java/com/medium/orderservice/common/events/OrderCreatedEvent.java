package com.medium.orderservice.common.events;

import com.medium.orderservice.common.model.Order;

import java.time.Instant;

public class OrderCreatedEvent extends BaseEvent{

    private Order order;

    public OrderCreatedEvent(Order order) {
        super(order.getOrderId(), OrderStatus.CREATED, Instant.now());
        this.order = order;
    }

    public Order getOrder() {
        return order;
    }

}
