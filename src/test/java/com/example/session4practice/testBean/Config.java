package com.example.session4practice.testBean;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class Config {

    @Bean
    public PrintHello printHello() {
        return new PrintHello();
    }

    @Bean
    public HelloCaller helloCaller() {
        return new HelloCaller();
    }
}
