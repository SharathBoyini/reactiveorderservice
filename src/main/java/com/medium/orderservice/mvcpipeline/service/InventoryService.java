package com.medium.orderservice.mvcpipeline.service;

import com.medium.orderservice.common.model.Order;
import org.springframework.stereotype.Service;

@Service
public class InventoryService {

    public void checkInventory(Order order) {
        simulateDelay();
        System.out.println("Inventory confirmed: " + order.getOrderId());
    }

    private void simulateDelay() {
        sleep(400);
    }

    private void sleep(long ms) {
        try { Thread.sleep(ms); } catch (InterruptedException ignored) {}
    }
}
