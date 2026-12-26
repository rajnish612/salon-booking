package com.server.service.offering.payload;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiExceptionResponse<T> {
    private LocalDateTime timeStamp;
    private T data;
    private String message;
    private int status;
    private String path;
}
