package com.server.booking.service.controller;

import com.server.booking.service.domain.BookingStatus;
import com.server.booking.service.payload.ApiResponse;
import com.server.booking.service.payload.request.CreateBookingRequestDTO;
import com.server.booking.service.payload.request.UpdateBookingRequestDTO;
import com.server.booking.service.payload.response.BookingDTO;
import com.server.booking.service.service.impl.BookingServiceImpl;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RequestMapping("/api/bookings")
@RestController
@RequiredArgsConstructor
public class BookingController {
    private final BookingServiceImpl bookingService;

    @PostMapping("/create/{salonId}/{customerId}")
    public ResponseEntity<ApiResponse<BookingDTO>> createBooking(@Valid @RequestBody CreateBookingRequestDTO dto, @PathVariable Long salonId, @PathVariable Long customerId) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(bookingService.createBooking(dto, salonId, customerId));
    }

    @PostMapping("/update/{bookingId}")
    public ResponseEntity<ApiResponse<BookingDTO>> updateBooking(@Valid @RequestBody UpdateBookingRequestDTO dto, @PathVariable Long bookingId) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(bookingService.updateBooking(dto, bookingId));
    }

    @PostMapping("/update/{bookingId}/status")
    public ResponseEntity<ApiResponse<BookingDTO>> updateBookingStatus(@PathVariable Long bookingId, @RequestParam(required = true) BookingStatus status) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(bookingService.updateBookingStatus(bookingId, status));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<BookingDTO>> getBookingById(@PathVariable Long id) {
        System.out.println("BookingController.getBookingById: id = " + id);
        return ResponseEntity.ok(bookingService.getBookingById(id));
    }

    @GetMapping("/salon/{salonId}")
    public ResponseEntity<ApiResponse<List<BookingDTO>>> getBookingsBySalonId(@PathVariable Long salonId) {
        return ResponseEntity.ok(bookingService.getBookingsBySaloonId(salonId));
    }

    @GetMapping("/date/{salonId}")
    public ResponseEntity<ApiResponse<List<BookingDTO>>> getBookingsByDate(@PathVariable Long salonId, @RequestParam(required = true) LocalDate date) {
        return ResponseEntity.ok(bookingService.getBookingsByDate(date, salonId));
    }

    @GetMapping("/customer/{customerId}")
    public ResponseEntity<ApiResponse<List<BookingDTO>>> getBookingsByCustomerId(@PathVariable Long customerId) {
        return ResponseEntity.ok(bookingService.getBookingsByCustomerId(customerId));
    }
}
