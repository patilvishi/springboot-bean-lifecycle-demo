package com.example.beanlifecycle.config;

import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;

public class CustomBean implements InitializingBean, DisposableBean {

    public CustomBean() {
        System.out.println("CustomBean: Constructor called");
    }

    @Override
    public void afterPropertiesSet() {
        System.out.println("CustomBean: afterPropertiesSet() - initialization logic");
    }

    @Override
    public void destroy() {
        System.out.println("CustomBean: destroy() - cleanup logic");
    }
}
