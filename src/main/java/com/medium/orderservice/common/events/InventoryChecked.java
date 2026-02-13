package com.medium.orderservice.common.events;

import java.time.Instant;
import java.util.UUID;

public class InventoryChecked extends BaseEvent{

    public InventoryChecked(UUID orderId) {
        super(orderId, OrderStatus.INVENTORY_CONFIRMED,Instant.now());
    }
}
