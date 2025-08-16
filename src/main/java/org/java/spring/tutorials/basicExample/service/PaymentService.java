package org.java.spring.tutorials.basicExample.service;

import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.stereotype.Service;

@Service
public class PaymentService implements InitializingBean, DisposableBean {

    private final String providerName;

    public void processPayment() {
        System.out.println("[PaymentService] Processing Payment");
    }

    public PaymentService(String providerName) {
        this.providerName = providerName;
    }
    @Override
    public void afterPropertiesSet() throws Exception {
        System.out.println("[PaymentService] afterPropertiesSet");
    }
    @Override
    public void destroy() throws Exception {
        System.out.println("[PaymentService] destroy");
    }
}
