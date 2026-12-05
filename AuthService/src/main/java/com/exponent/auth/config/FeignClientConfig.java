package com.exponent.auth.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import feign.RequestInterceptor;

@Configuration
public class FeignClientConfig {
	
    @Value("${internal.service.secret}")
    private String internalServiceSecret;
    
    
    @Bean
    public RequestInterceptor requestInterceptor() {

        return requestTemplate -> {
            requestTemplate.header(
                    "X-INTERNAL-SERVICE-KEY",
                    internalServiceSecret
            );
        };
    }

}
