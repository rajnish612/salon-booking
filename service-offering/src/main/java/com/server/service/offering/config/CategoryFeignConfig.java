package com.server.service.offering.config;

import com.server.service.offering.feign.CategoryErrorDecoder;
import feign.codec.ErrorDecoder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CategoryFeignConfig {
    @Bean
    public ErrorDecoder categoryErrorDecoder() {
        return new CategoryErrorDecoder();
    }
}
