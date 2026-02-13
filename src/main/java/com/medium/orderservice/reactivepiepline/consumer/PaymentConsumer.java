package com.medium.orderservice.reactivepiepline.consumer;

import com.medium.orderservice.common.events.InventoryChecked;
import com.medium.orderservice.common.events.PaymentProcessedEvent;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.function.Consumer;

@Configuration
public class PaymentConsumer {

    @Bean
    public Consumer<InventoryChecked> payment() {

        return event -> {

            simulateDelay();

            System.out.println("Payment done: " + event.getOrderId());

            var next = new PaymentProcessedEvent(event.getOrderId());
        };
    }

    private void simulateDelay() {
        try { Thread.sleep(300); } catch (Exception ignored) {}
    }


}
