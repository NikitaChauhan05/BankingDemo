package com.example.bank.customer.config;

import feign.RequestInterceptor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FeignConfig {

    @Bean
    public RequestInterceptor jwtForwardInterceptor() {
        return requestTemplate -> {
            // JWT is already validated at Gateway
        };
    }
}
