package com.learn.springboot.AppConfig;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

class TestBeanCreation {
    public TestBeanCreation(){
        System.out.println("TestBeanCreation initialized");
    }
}

@Configuration
public class AppConfig {

    @Bean
    public TestBeanCreation ceateTestBeanCreation(){
        return new TestBeanCreation();
    }
}
