package com.medium.orderservice.common.events;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BaseEvent {

    protected UUID orderId;

    protected OrderStatus status;

    protected Instant timestamp;
}
