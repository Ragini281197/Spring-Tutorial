package org.java.spring.tutorials.basicExample.Config;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

@Configuration
@Profile("prod")
public class prodConfig {

    public  prodConfig() {
        System.out.println("prodConfig() Loaded");
    }
}
