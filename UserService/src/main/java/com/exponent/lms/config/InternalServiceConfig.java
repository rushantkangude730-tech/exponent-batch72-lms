package com.exponent.lms.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Configuration
public class InternalServiceConfig {

    @Value("${internal.service.secret}")
    private String internalServiceSecret;

    public String getInternalServiceSecret() {
        return internalServiceSecret;
    }
}
