package org.java.spring.tutorials.basicExample.service;

import org.springframework.stereotype.Service;

@Service
public class ShippingService {

    public void shipOrder() {
        System.out.println("shipOrder()");
    }
}
