package com.server.booking.service.service;

import com.server.booking.service.domain.BookingStatus;
import com.server.booking.service.payload.ApiResponse;
import com.server.booking.service.payload.request.CreateBookingRequestDTO;
import com.server.booking.service.payload.request.UpdateBookingRequestDTO;
import com.server.booking.service.payload.response.BookingDTO;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;

public interface BookingService {

    ApiResponse<BookingDTO> createBooking(CreateBookingRequestDTO dto,Long salonId, Long customerId);

    ApiResponse<BookingDTO> updateBooking(UpdateBookingRequestDTO dto, Long bookingId);

    ApiResponse<BookingDTO> updateBookingStatus(
            Long bookingId,
            BookingStatus status
    );


    ApiResponse<List<BookingDTO>> getBookingsByCustomerId(Long customerId);

    ApiResponse<List<BookingDTO>> getBookingsBySaloonId(Long salonId);

    ApiResponse<BookingDTO> getBookingById(Long bookingId);

    ApiResponse<List<BookingDTO>> getBookingsByDate(LocalDate date, Long salonId);
}
