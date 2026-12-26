package com.server.payment.service.payload.response;

import com.server.payment.service.domain.PaymentMethod;
import com.server.payment.service.domain.PaymentOrderStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PaymentDTO {

    private Long id;

    private Long amount;

    private PaymentOrderStatus status = PaymentOrderStatus.PENDING;
    private PaymentMethod paymentMethod;

    private String paymentLinkId;
    private Long userId;

    private Long bookingId;
    private Long salonId;
}
