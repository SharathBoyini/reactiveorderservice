package com.medium.orderservice.common.events;

import java.time.Instant;
import java.util.UUID;

public class OrderValidatedEvent extends BaseEvent{

    public OrderValidatedEvent(UUID orderId) {
        super(orderId, OrderStatus.VALIDATED, Instant.now());
    }
}
