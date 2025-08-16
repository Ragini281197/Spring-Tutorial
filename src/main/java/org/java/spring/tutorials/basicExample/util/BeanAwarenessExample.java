package org.java.spring.tutorials.basicExample.util;

import org.springframework.beans.factory.BeanNameAware;

public class BeanAwarenessExample implements BeanNameAware {


    @Override
    public void setBeanName(String name) {
        System.out.println("Bean Name is set by Spring");
    }

    public void logMessage(String message) {
        System.out.println("[Logger]: " + message);
    }
}
