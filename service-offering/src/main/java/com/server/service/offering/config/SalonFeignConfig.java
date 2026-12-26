package com.server.service.offering.config;

import com.server.service.offering.feign.SalonErrorDecoder;
import feign.codec.ErrorDecoder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SalonFeignConfig {

    @Bean
    public ErrorDecoder salonErrorDecoder() {
        return new SalonErrorDecoder();
    }
}
