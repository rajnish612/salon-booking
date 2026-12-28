package com.server.booking.service.service.impl;

import com.server.booking.service.client.SalonClient;
import com.server.booking.service.client.ServiceOfferingClient;
import com.server.booking.service.client.UserClient;
import com.server.booking.service.domain.BookingStatus;
import com.server.booking.service.entity.Booking;
import com.server.booking.service.exception.ApiException;
import com.server.booking.service.payload.ApiResponse;
import com.server.booking.service.payload.SalonDTO;
import com.server.booking.service.payload.request.CreateBookingRequestDTO;
import com.server.booking.service.payload.request.UpdateBookingRequestDTO;
import com.server.booking.service.payload.response.BookingDTO;
import com.server.booking.service.repository.BookingRepository;
import com.server.booking.service.service.BookingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BookingServiceImpl implements BookingService {

    private final BookingRepository bookingRepository;
    private final UserClient userClient;
    private final SalonClient salonClient;
    private final ServiceOfferingClient serviceOfferingClient;

    @Override
    public ApiResponse<BookingDTO> createBooking(CreateBookingRequestDTO dto, Long salonId, Long customerId) {
        if (salonId == null || customerId == null) {
            throw new ApiException("Salon ID and Customer ID cannot be null", HttpStatus.BAD_REQUEST);
        }
        userClient.getUserById(customerId); // Validate customer existence
        salonClient.getSalonById(salonId); // Validate salon existence
        serviceOfferingClient.getServiceByIds(dto.getServiceIds()); // Validate service existence
        validateBooking(salonId, dto.getStartTime(), dto.getEndTime()); // Validate booking
        Booking booking = Booking.builder()
                .customerId(customerId)
                .salonId(salonId)
                .startTime(dto.getStartTime())
                .endTime(dto.getEndTime())
                .serviceIds(dto.getServiceIds())
                .status(BookingStatus.PENDING)
                .totalServices(dto.getServiceIds()
                        .size())
                .build();

        Booking savedBooking = bookingRepository.save(booking);

        return ApiResponse.<BookingDTO>builder()
                .data(mapToDTO(savedBooking))
                .message("Booking created successfully")
                .status(HttpStatus.CREATED.value())
                .build();

    }

    @Override
    public ApiResponse<BookingDTO> updateBooking(UpdateBookingRequestDTO dto, Long bookingId) {
        serviceOfferingClient.getServiceByIds(dto.getServiceIds()); // Validate service existence

        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new ApiException("Booking not found", HttpStatus.NOT_FOUND));
        booking.setStartTime(dto.getStartTime());
        booking.setEndTime(dto.getEndTime());
        booking.setServiceIds(dto.getServiceIds());
        booking.setTotalServices(dto.getServiceIds()
                .size());

        Booking updatedBooking = bookingRepository.save(booking);

        return ApiResponse.<BookingDTO>builder()
                .data(mapToDTO(updatedBooking))
                .message("Booking updated successfully")
                .status(HttpStatus.OK.value())
                .build();
    }

    @Override
    public ApiResponse<BookingDTO> updateBookingStatus(Long bookingId, BookingStatus status) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new ApiException("Booking not found", HttpStatus.NOT_FOUND));
        booking.setStatus(status);
        Booking updatedBooking = bookingRepository.save(booking);
        return ApiResponse.<BookingDTO>builder()
                .data(mapToDTO(updatedBooking))
                .message("Booking status updated successfully")
                .status(HttpStatus.OK.value())
                .build();

    }

    @Override
    public ApiResponse<List<BookingDTO>> getBookingsByCustomerId(Long customerId) {
        if (customerId == null) {
            throw new ApiException("Customer ID cannot be null", HttpStatus.BAD_REQUEST);
        }
        userClient.getUserById(customerId); // Validate customer existence
        List<Booking> bookings = bookingRepository.findByCustomerId(customerId);
        List<BookingDTO> bookingDTOs = bookings.stream()
                .map(this::mapToDTO)
                .toList();
        return ApiResponse.<List<BookingDTO>>builder()
                .data(bookingDTOs)
                .message("Bookings retrieved successfully")
                .status(HttpStatus.OK.value())
                .build();
    }

    @Override
    public ApiResponse<List<BookingDTO>> getBookingsBySaloonId(Long salonId) {
        if (salonId == null) {
            throw new ApiException("Customer ID cannot be null", HttpStatus.BAD_REQUEST);
        }
        salonClient.getSalonById(salonId); // Validate salon existence
        List<Booking> bookings = bookingRepository.findBySalonId(salonId);
        List<BookingDTO> bookingDTOs = bookings.stream()
                .map(this::mapToDTO)
                .toList();
        return ApiResponse.<List<BookingDTO>>builder()
                .data(bookingDTOs)
                .message("Bookings retrieved successfully")
                .status(HttpStatus.OK.value())
                .build();
    }

    @Override
    public ApiResponse<BookingDTO> getBookingById(Long bookingId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new ApiException("Booking not found", HttpStatus.NOT_FOUND));
        return ApiResponse.<BookingDTO>builder()
                .data(mapToDTO(booking))
                .message("Booking retrieved successfully")
                .status(HttpStatus.OK.value())
                .build();
    }

    @Override
    public ApiResponse<List<BookingDTO>> getBookingsByDate(LocalDate date, Long saloonId) {
        if (saloonId == null) {
            throw new ApiException("Salon ID cannot be null", HttpStatus.BAD_REQUEST);
        }
        salonClient.getSalonById(saloonId); // Validate salon existence
        List<Booking> bookings = bookingRepository.findBySalonIdAndStartTimeGreaterThanEqualAndStartTimeLessThan(
                saloonId,
                date.atStartOfDay(),
                date.plusDays(1)
                        .atStartOfDay()
        );
        List<BookingDTO> bookingDTOs = bookings.stream()
                .map(this::mapToDTO)
                .toList();
        return ApiResponse.<List<BookingDTO>>builder()
                .data(bookingDTOs)
                .message("Bookings retrieved successfully")
                .status(HttpStatus.OK.value())
                .build();
    }

    private BookingDTO mapToDTO(Booking booking) {
        return BookingDTO.builder()
                .id(booking.getId())
                .saloonId(booking.getSalonId())
                .customerId(booking.getCustomerId())
                .startTime(booking.getStartTime())
                .endTime(booking.getEndTime())
                .serviceIds(booking.getServiceIds())
                .status(booking.getStatus())
                .totalServices(booking.getTotalServices())
                .build();
    }

    public void validateBooking(Long salonId, LocalDateTime startTime, LocalDateTime endTime) {
        ApiResponse<SalonDTO> salonDTOApiResponse = salonClient.getSalonById(salonId); // Validate salon existence
        SalonDTO salon = salonDTOApiResponse.getData();
        if (salon.getOpenTime()
                .isAfter(startTime.toLocalTime()) || salon.getCloseTime()
                .isBefore(endTime.toLocalTime()) || startTime.isAfter(endTime)) {
            throw new ApiException("Booking time is outside of salon operating hours", HttpStatus.BAD_REQUEST);
        }
        bookingRepository.findBySalonIdAndStartTimeGreaterThanEqualAndStartTimeLessThan(salonId, startTime, endTime)
                .stream()
                .findFirst()
                .ifPresent(existingBooking -> {
                    throw new ApiException("The salon is already booked for the selected time slot", HttpStatus.CONFLICT);
                });

    }
}
