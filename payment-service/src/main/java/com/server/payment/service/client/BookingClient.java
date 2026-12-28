package com.server.payment.service.client;

import com.server.payment.service.config.BookingFeignConfig;
import com.server.payment.service.domain.BookingStatus;
import com.server.payment.service.payload.ApiResponse;
import com.server.payment.service.payload.BookingDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(value = "BOOKING-SERVICE", path = "/api/bookings", configuration = BookingFeignConfig.class)
public interface BookingClient {

    @GetMapping("/{id}")
    ApiResponse<BookingDTO> getBookingById(@PathVariable Long id);

    @PostMapping("/update/{bookingId}/status")
    ApiResponse<BookingDTO> updateBookingStatus(@PathVariable Long bookingId, @RequestParam(required = true) BookingStatus status);
}