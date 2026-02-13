package com.medium.orderservice.reactivepiepline.publisher;

import com.medium.orderservice.common.events.OrderCreatedEvent;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

@Component
public class OrderEventPublisher {

    @Autowired
    private  StreamBridge bridge;



    public Mono<Void> publish(OrderCreatedEvent event) {

        System.out.println(event.toString());
        return Mono.fromRunnable(() ->
                bridge.send("orderCreated-out-0", event)
        );
    }
}
