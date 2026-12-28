package com.server.payment.service.controller;

import com.server.payment.service.domain.PaymentMethod;
import com.server.payment.service.payload.ApiResponse;
import com.server.payment.service.payload.response.PaymentDTO;
import com.server.payment.service.payload.response.PaymentLinkDTO;
import com.server.payment.service.service.impl.PaymentServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentController {
    private final PaymentServiceImpl paymentService;

    @PostMapping("/create-order/{userId}/{bookingId}/{paymentMethod}")
    public ResponseEntity<ApiResponse<PaymentLinkDTO>> createOrder(@PathVariable Long userId, @PathVariable Long bookingId, @PathVariable PaymentMethod paymentMethod) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(
                        paymentService.createOrder(userId, bookingId, paymentMethod));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<PaymentDTO>> getPaymentOrderById(Long id) {

        return ResponseEntity.ok(paymentService.getPaymentOrderById(id));
    }

    @GetMapping("/payment-id/{paymentId}")
    public ResponseEntity<ApiResponse<PaymentDTO>> getPaymentOrderByPaymentId(String paymentId) {
        return ResponseEntity.ok(paymentService.getPaymentOrderByPaymentId(paymentId));
    }

    @PostMapping("/webhook")
    public ResponseEntity<String> handleWebhook(@RequestBody String payload,
                                                @RequestHeader("X-Razorpay-Signature") String signature,
                                                @RequestHeader("x-razorpay-event-id") String eventId) {
        paymentService.processPayment(payload, signature, eventId);
        return ResponseEntity.ok("Webhook received successfully");
    }

}
