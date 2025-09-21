package com.example.beanlifecycle.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CustomBeanConfig {

    @Bean
    public CustomBean customBean() {
        return new CustomBean();
    }
}
