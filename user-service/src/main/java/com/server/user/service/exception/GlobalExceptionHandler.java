package com.server.user.service.exception;

import com.server.user.service.payload.ApiExceptionResponse;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    private ApiExceptionResponse buildApiExceptionResponse(ApiException ex, HttpServletRequest request) {
        return ApiExceptionResponse.builder()
                .timeStamp(java.time.LocalDateTime.now())
                .message(ex.getMessage())
                .status(ex.getStatus()
                        .value())
                .build();
    }

    @ExceptionHandler(ApiException.class)
    public ResponseEntity<ApiExceptionResponse> handleApiException(ApiException ex, HttpServletRequest request) {

        return ResponseEntity.status(ex.getStatus())
                .body(buildApiExceptionResponse(ex, request));
    }
}