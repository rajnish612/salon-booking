package com.server.category.service.exception;

import com.server.category.service.payload.ApiExceptionResponse;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.context.support.DefaultMessageSourceResolvable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;
import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {

    private <T> ApiExceptionResponse<T> buildApiExceptionResponse(T data, String message, int status, HttpServletRequest request) {
        return ApiExceptionResponse.<T>builder()
                .data(data)
                .path(request.getRequestURI())
                .timeStamp(java.time.LocalDateTime.now())
                .message(message)
                .status(status)
                .build();
    }

    @ExceptionHandler(ApiException.class)
    public ResponseEntity<ApiExceptionResponse<Void>> handleApiException(ApiException ex, HttpServletRequest request) {
        return ResponseEntity.status(ex.getStatus())
                .body(buildApiExceptionResponse(
                        null,
                        ex.getMessage(),
                        ex.getStatus()
                                .value(),
                        request
                ));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiExceptionResponse<Map<String, String>>> handleMethodArgumentNotValidException(MethodArgumentNotValidException ex, HttpServletRequest request) {
        System.out.println("CUSTOM EXCEPTION HANDLER INVOKED");
        Map<String, String> errors = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .collect(Collectors.toMap(FieldError::getField, DefaultMessageSourceResolvable::getDefaultMessage, (existing, replacement) -> existing + ", " + replacement));

        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(buildApiExceptionResponse(errors, "Validation Failed", ex.getStatusCode()
                        .value(), request));
    }
}