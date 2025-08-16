package org.java.spring.tutorials.basicExample.service;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Configuration
@Scope(ConfigurableBeanFactory.SCOPE_PROTOTYPE)
public class OrderIdGenerator {

    private final String orderId = UUID.randomUUID().toString();


    public OrderIdGenerator() {
        System.out.println("OrderIdGenerator Constructor Called");

    }

    public String getOrderId() {
        return orderId;
    }

    @PostConstruct
    public void init() {
        System.out.println("OrderIdGenerator Init Called and PostConstruct bean created with orderId : "+orderId);
    }

    @PreDestroy
    public void destroy() {
        System.out.println("Bean destroyed with orderId : "+orderId);
    }


}
