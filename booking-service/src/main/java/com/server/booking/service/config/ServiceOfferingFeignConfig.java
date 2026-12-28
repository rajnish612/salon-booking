package com.server.booking.service.config;

import com.server.booking.service.feign.ServiceOfferingErrorDecoder;
import feign.codec.ErrorDecoder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ServiceOfferingFeignConfig {
    @Bean
    public ErrorDecoder serviceOfferingErrorDecoder() {
        return new ServiceOfferingErrorDecoder();
    }
}
