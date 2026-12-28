package com.server.payment.service.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@Data
@ConfigurationProperties(prefix = "razorpay")
public class RazorPayConfig {
    private String keyId;
    private String keySecret;
}
