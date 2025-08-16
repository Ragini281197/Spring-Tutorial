package org.java.spring.tutorials;

import org.java.spring.tutorials.basicExample.service.OrderService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class OrderDemo {


    public static void main(String[] args) {

      SpringApplication.run(OrderDemo.class, args);

    }

    @Bean
    CommandLineRunner run(OrderService orderService) {
        return args -> {
            orderService.createOrder();
            orderService.createOrder();
            orderService.createOrder();
        };
    }
}
