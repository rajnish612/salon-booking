package com.server.payment.service.service.impl;
import com.server.payment.service.domain.PaymentMethod;
import com.server.payment.service.payload.ApiResponse;
import com.server.payment.service.payload.response.PaymentDTO;
import com.server.payment.service.payload.response.PaymentLinkDTO;
import com.server.payment.service.service.PaymentService;

public class PaymentServiceImpl implements PaymentService {
    @Override
    public ApiResponse<PaymentLinkDTO> createOrder(Long userId, Long bookingId, PaymentMethod paymentMethod) {
        return null;
    }

    @Override
    public ApiResponse<PaymentDTO> getPaymentOrderById(Long id) {
        return null;
    }

    @Override
    public ApiResponse<PaymentDTO> getPaymentOrderByPaymentId(String paymentId) {
        return null;
    }

    @Override
    public ApiResponse<PaymentLinkDTO> createRazorPayPaymentLink(Long userId, Long amount, Long orderId) {
        return null;
    }

    @Override
    public ApiResponse<PaymentLinkDTO> createStripePaymentLink(Long userId, Long amount, Long orderId) {
        return null;
    }
}
