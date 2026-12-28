package com.server.payment.service.feign;

import com.server.payment.service.exception.ApiException;
import feign.Response;
import feign.codec.ErrorDecoder;
import org.springframework.http.HttpStatus;

public class ServiceOfferingErrorDecoder implements ErrorDecoder {
    @Override
    public Exception decode(String s, Response response) {
        return switch (response.status()) {
            case 400 -> new ApiException("Bad Request", HttpStatus.BAD_REQUEST);
            case 404 -> new ApiException("Services not found", HttpStatus.NOT_FOUND);
            default -> new ApiException("Internal Server Error", HttpStatus.INTERNAL_SERVER_ERROR);
        };
    }
}
