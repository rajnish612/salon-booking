package com.server.booking.service.config;

import com.server.booking.service.feign.SalonErrorDecoder;
import com.server.booking.service.feign.UserErrorDecoder;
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
