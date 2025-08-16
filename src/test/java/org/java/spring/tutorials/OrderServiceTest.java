package org.java.spring.tutorials;

import org.java.spring.tutorials.basicExample.service.OrderService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = "feature.payment.enabled=true")
class OrderServiceTest {

    @Autowired
    private OrderService orderService;

    @Test
    void testOrderCreationGeneratesDifferentIds() {
        orderService.createOrder();
        orderService.createOrder();
        orderService.createOrder();
        // You should see 3 different IDs in the logs
    }
}
