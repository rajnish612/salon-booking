package com.server.payment.service.entity;

import com.server.payment.service.domain.PaymentMethod;
import com.server.payment.service.domain.PaymentOrderStatus;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class PaymentOrder {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "payment_order_sequence")
    @SequenceGenerator(name = "payment_order_sequence", sequenceName = "payment_order_sequence", allocationSize = 1)
    private Long id;
    @Column(nullable = false)
    private Long amount;

    @Builder.Default
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PaymentOrderStatus status = PaymentOrderStatus.PENDING;
    @Column(nullable = false)
    private PaymentMethod paymentMethod;

    private String paymentLinkId;
    @Column(nullable = false)
    private Long userId;

    @Column(nullable = false)
    private Long bookingId;
    @Column(nullable = false)
    private Long salonId;


}
