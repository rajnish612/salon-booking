package com.server.payment.service.payload;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ApiExceptionResponse {
    private LocalDateTime timeStamp;
    private String message;
    private int status;
    private String path;
}
