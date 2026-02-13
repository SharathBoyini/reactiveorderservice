package com.medium.orderservice.mvcpipeline.service;

import com.medium.orderservice.common.model.Order;
import org.springframework.stereotype.Service;

@Service
public class ValidationService {

    public void validate(Order order) {
        simulateDelay();
        System.out.println("Order validated: " + order.getOrderId());
    }

    private void simulateDelay() {
        sleep(300);
    }

    private void sleep(long ms) {
        try { Thread.sleep(ms); } catch (InterruptedException ignored) {}
    }
}
