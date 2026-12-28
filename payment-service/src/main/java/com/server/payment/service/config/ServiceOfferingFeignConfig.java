package com.server.payment.service.config;

import com.server.payment.service.feign.ServiceOfferingErrorDecoder;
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
