package com.medium.orderservice.common.events;

import java.time.Instant;
import java.util.UUID;

public class PaymentProcessedEvent extends BaseEvent{

    public PaymentProcessedEvent(UUID orderId) {
        super(orderId, OrderStatus.PAYMENT_COMPLETED,Instant.now());
    }
}
