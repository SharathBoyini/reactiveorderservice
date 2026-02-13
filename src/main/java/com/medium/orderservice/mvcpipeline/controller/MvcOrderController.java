package com.medium.orderservice.mvcpipeline.controller;

import com.medium.orderservice.common.model.Order;
import com.medium.orderservice.mvcpipeline.service.FullfilmentService;
import com.medium.orderservice.mvcpipeline.service.InventoryService;
import com.medium.orderservice.mvcpipeline.service.PaymentService;
import com.medium.orderservice.mvcpipeline.service.ValidationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;
import java.util.UUID;

@RestController
@RequestMapping("/mvc/orders")
public class MvcOrderController {


    @Autowired
    private  ValidationService validation;

    @Autowired
    private  InventoryService inventory;

    @Autowired
    private  PaymentService payment;

    @Autowired
    private  FullfilmentService fulfillment;

    @PostMapping
    public String processOrder(@RequestBody Order order) {

        order.setOrderId(UUID.randomUUID());
        order.setCreatedAt(Instant .now());

        validation.validate(order);
        inventory.checkInventory(order);
        payment.processPayment(order);
        fulfillment.fulfill(order);

        return "MVC Order Completed: " + order.getOrderId();
    }

}
