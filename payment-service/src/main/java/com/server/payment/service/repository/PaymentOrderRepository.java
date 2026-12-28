package com.server.payment.service.repository;

import com.server.payment.service.domain.PaymentOrderStatus;
import com.server.payment.service.entity.PaymentOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PaymentOrderRepository extends JpaRepository<PaymentOrder, Long> {
    Optional<PaymentOrder> findByPaymentLinkId(String paymentLinkId);
    Boolean existsByBookingIdAndStatus(Long bookingId, PaymentOrderStatus status);
}
