package com.medium.orderservice.reactivepiepline.consumer;


import com.medium.orderservice.common.events.PaymentProcessedEvent;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.function.Consumer;

@Configuration
public class FulfillmentConsumer {

    @Bean
    public Consumer<PaymentProcessedEvent> fulfillment() {

        return event -> {

            simulateDelay();

            System.out.println("Fulfilled: " + event.getOrderId());
        };
    }


    private void simulateDelay() {
        try { Thread.sleep(300); } catch (Exception ignored) {}
    }
}
