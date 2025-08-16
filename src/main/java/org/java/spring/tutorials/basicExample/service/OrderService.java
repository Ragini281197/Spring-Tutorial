package org.java.spring.tutorials.basicExample.service;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    private final ObjectProvider<OrderIdGenerator> orderIdGenerator;

    public OrderService(ObjectProvider<OrderIdGenerator> orderIdGenerator) {
        this.orderIdGenerator = orderIdGenerator;
        System.out.println("OrderService Constructor Called");
    }

    public void createOrder() {
        System.out.println("OrderService createOrder() Called");
        OrderIdGenerator orderIdGenerator = this.orderIdGenerator.getObject();
        System.out.println("Created order with orderId : "+orderIdGenerator.getOrderId());

    }

    @PostConstruct
    public void init() {
        System.out.println("OrderService init() Called, Singleton bean is ready");
    }

    @PreDestroy
    public void destroy() {
        System.out.println("OrderService destroy() Called, cleaning up singleton");
    }
}
