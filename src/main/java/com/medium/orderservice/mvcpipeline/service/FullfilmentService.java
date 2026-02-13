package com.medium.orderservice.mvcpipeline.service;

import com.medium.orderservice.common.model.Order;
import org.springframework.stereotype.Service;

@Service
public class FullfilmentService {

    public void fulfill(Order order) {
        simulateDelay();
        System.out.println("Order fulfilled: " + order.getOrderId());
    }

    private void simulateDelay() {
        sleep(300);
    }

    private void sleep(long ms) {
        try { Thread.sleep(ms); } catch (InterruptedException ignored) {}
    }
}
