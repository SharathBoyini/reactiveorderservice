package com.medium.orderservice.reactivepiepline.consumer;

import com.medium.orderservice.common.events.OrderCreatedEvent;
import com.medium.orderservice.common.events.OrderValidatedEvent;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.function.Consumer;

@Configuration
public class ValidationConsumer {

    @Bean
    public Consumer<OrderCreatedEvent> validate() {

        return event -> {

            simulateDelay();

            System.out.println("Validated: " + event.getOrderId());

            var next = new OrderValidatedEvent(event.getOrderId());
        };
    }

    private void simulateDelay() {
        try { Thread.sleep(300); } catch (Exception ignored) {}
    }
}
