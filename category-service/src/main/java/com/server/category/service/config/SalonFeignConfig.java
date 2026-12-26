package com.server.category.service.config;

import com.server.category.service.feign.SalonErrorDecoder;
import feign.codec.ErrorDecoder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SalonFeignConfig {

    @Bean
    public ErrorDecoder errorDecoder() {
        return new SalonErrorDecoder();
    }
}
