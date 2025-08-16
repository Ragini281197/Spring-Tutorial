package org.java.spring.tutorials;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.stereotype.Component;

@Component
public class MyBean implements InitializingBean, DisposableBean {

    @PostConstruct
    public void init() {
        System.out.println("PostConstruct Called");
    }

    @PreDestroy
    public void preDestroy() {
        System.out.println("PreDestroy Called");
    }

    @Override
    public void destroy() throws Exception {
        System.out.println("MyBean destroy");
    }

    @Override
    public void afterPropertiesSet() throws Exception {
        System.out.println("MyBean afterPropertiesSet");
    }
}
