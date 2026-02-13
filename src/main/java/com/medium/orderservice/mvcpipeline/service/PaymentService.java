package com.medium.orderservice.mvcpipeline.service;

import com.medium.orderservice.common.model.Order;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {

    public void processPayment(Order order) {
        simulateDelay();
        System.out.println("Payment completed: " + order.getOrderId());
    }

    private void simulateDelay() {
        sleep(500);
    }

    private void sleep(long ms) {
        try { Thread.sleep(ms); } catch (InterruptedException ignored) {}
    }
}
