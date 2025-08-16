package org.java.spring.tutorials.basicExample.Config;

import org.java.spring.tutorials.basicExample.service.PaymentService;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean
    @ConditionalOnProperty(name = "feature.payment.enabled", havingValue = "true", matchIfMissing = true)
    public PaymentService paymentService() {
        return new PaymentService("PayPal");
    }
}
