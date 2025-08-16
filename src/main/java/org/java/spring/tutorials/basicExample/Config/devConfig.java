package org.java.spring.tutorials.basicExample.Config;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

@Configuration
@Profile("dev")
public class devConfig {

    public devConfig() {
        System.out.println("devConfig() Loaded");
    }
}
