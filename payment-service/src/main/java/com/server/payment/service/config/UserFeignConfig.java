package com.server.payment.service.config;

import com.server.payment.service.feign.UserErrorDecoder;
import feign.codec.ErrorDecoder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class UserFeignConfig {

    @Bean
    public ErrorDecoder userErrorDecoder() {
        return new UserErrorDecoder();
    }
}
