package com.medium.orderservice.reactivepiepline.controller;

import com.medium.orderservice.common.events.OrderCreatedEvent;
import com.medium.orderservice.common.model.Order;
import com.medium.orderservice.reactivepiepline.publisher.OrderEventPublisher;
import com.medium.orderservice.reactivepiepline.service.PipelineService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

import java.time.Instant;
import java.util.UUID;

@RestController
@RequestMapping("/reactive/orders")
public class ReactiveOrderController {

    private final OrderEventPublisher publisher;

    @Autowired
    private PipelineService pipelineService;

    public ReactiveOrderController(OrderEventPublisher publisher) {
        this.publisher = publisher;
    }

    @PostMapping
    public Mono<String> createOrder(@RequestBody Order order) {

        order.setOrderId(UUID.randomUUID());
        order.setCreatedAt(Instant.now());

        return publisher.publish(new OrderCreatedEvent(order))
                .thenReturn("Reactive order submitted: " + order.getOrderId());
    }

    @PostMapping("/withoutkafka")
    public Mono<String> createWithoutKafka(@RequestBody Order order) {

        return pipelineService.process(order)
                .thenReturn("Reactive pipeline completed");
    }
}
