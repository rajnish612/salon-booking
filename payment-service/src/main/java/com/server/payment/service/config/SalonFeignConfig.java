package com.server.payment.service.config;

import com.server.payment.service.feign.SalonErrorDecoder;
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
