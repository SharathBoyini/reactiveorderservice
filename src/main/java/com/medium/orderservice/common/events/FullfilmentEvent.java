package com.medium.orderservice.common.events;


import java.time.Instant;
import java.util.UUID;

public class FullfilmentEvent extends BaseEvent {

    public FullfilmentEvent(UUID orderId) {
        super(orderId, OrderStatus.FULFILLED,Instant.now());
    }
}
