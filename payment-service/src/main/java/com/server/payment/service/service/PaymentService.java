package com.server.payment.service.service;

import com.server.payment.service.domain.PaymentMethod;
import com.server.payment.service.payload.ApiResponse;
import com.server.payment.service.payload.response.PaymentLinkDTO;
import com.server.payment.service.payload.response.PaymentDTO;

public interface PaymentService {
    ApiResponse<PaymentLinkDTO> createOrder(Long userId, Long bookingId, PaymentMethod paymentMethod);

    ApiResponse<PaymentDTO> getPaymentOrderById(Long id);

    ApiResponse<PaymentDTO> getPaymentOrderByPaymentId(String paymentId);

    ApiResponse<PaymentLinkDTO> createRazorPayPaymentLink(Long userId, Long amount, Long orderId);

    ApiResponse<PaymentLinkDTO> createStripePaymentLink(Long userId, Long amount, Long orderId);

}
