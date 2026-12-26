package com.server.booking.service.repository;

import com.server.booking.service.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {
    List<Booking> findByCustomerId(Long customerId);

    List<Booking> findBySalonId(Long salonId);

    List<Booking> findBySalonIdAndStartTimeGreaterThanEqualAndStartTimeLessThan(Long salonId, LocalDateTime startTime, LocalDateTime endTime);
}
