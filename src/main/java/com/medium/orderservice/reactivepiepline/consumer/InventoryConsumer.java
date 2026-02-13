package com.medium.orderservice.reactivepiepline.consumer;

import com.medium.orderservice.common.events.InventoryChecked;
import com.medium.orderservice.common.events.OrderValidatedEvent;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.function.Consumer;

@Configuration
public class InventoryConsumer {

    @Bean
    public Consumer<OrderValidatedEvent> inventory() {

        return event -> {

            simulateDelay();

            System.out.println("Inventory OK: " + event.getOrderId());

            var next = new InventoryChecked(event.getOrderId());
        };
    }

    private void simulateDelay() {
        try { Thread.sleep(300); } catch (Exception ignored) {}
    }

}
