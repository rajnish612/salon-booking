package com.server.payment.service.service;

import com.razorpay.PaymentLink;
import com.server.payment.service.domain.PaymentMethod;
import com.server.payment.service.payload.ApiResponse;
import com.server.payment.service.payload.UserDTO;
import com.server.payment.service.payload.response.PaymentLinkDTO;
import com.server.payment.service.payload.response.PaymentDTO;

public interface PaymentService {
    ApiResponse<PaymentLinkDTO> createOrder(Long userId, Long bookingId, PaymentMethod paymentMethod);

    ApiResponse<PaymentDTO> getPaymentOrderById(Long id);

    ApiResponse<PaymentDTO> getPaymentOrderByPaymentId(String paymentId);

    PaymentLink createRazorPayPaymentLink(UserDTO userDTO, Long amount, Long orderId);

    void processPayment(String payload, String signature, String eventId);

}
