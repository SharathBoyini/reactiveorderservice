package com.medium.orderservice.common.events;

public enum OrderStatus {

    CREATED,
    VALIDATED,
    INVENTORY_CONFIRMED,
    PAYMENT_COMPLETED,
    FULFILLED,
    FAILED
}
