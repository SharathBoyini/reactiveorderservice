package com.medium.orderservice.reactivepiepline.service;

import com.medium.orderservice.common.model.Order;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.time.Duration;


@Service
public class PipelineService {

    public Mono<Order>

    process(Order order) {

        return validate(order)
                .flatMap(this::inventory)
                .flatMap(this::payment)
                .flatMap(this::fulfillment);
    }

    private Mono<Order> validate(Order order) {
        return Mono.delay(Duration.ofMillis(300))
                .doOnNext(i -> System.out.println("Validated"))
                .thenReturn(order);
    }

    private Mono<Order> inventory(Order order) {
        return Mono.delay(Duration.ofMillis(400))
                .doOnNext(i -> System.out.println("Inventory OK"))
                .thenReturn(order);
    }

    private Mono<Order> payment(Order order) {
        return Mono.delay(Duration.ofMillis(500))
                .doOnNext(i -> System.out.println("Payment done"))
                .thenReturn(order);
    }

    private Mono<Order> fulfillment(Order order) {
        return Mono.delay(Duration.ofMillis(300))
                .doOnNext(i -> System.out.println("Fulfilled"))
                .thenReturn(order);
    }
}
