package com.server.payment.service.service.impl;

import com.razorpay.PaymentLink;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;
import com.razorpay.Utils;
import com.server.payment.service.client.BookingClient;
import com.server.payment.service.client.SalonClient;
import com.server.payment.service.client.ServiceOfferingClient;
import com.server.payment.service.client.UserClient;
import com.server.payment.service.config.RazorPayConfig;
import com.server.payment.service.domain.BookingStatus;
import com.server.payment.service.domain.PaymentMethod;
import com.server.payment.service.domain.PaymentOrderStatus;
import com.server.payment.service.entity.PaymentOrder;
import com.server.payment.service.exception.ApiException;
import com.server.payment.service.payload.ApiResponse;
import com.server.payment.service.payload.BookingDTO;
import com.server.payment.service.payload.ServiceDTO;
import com.server.payment.service.payload.UserDTO;
import com.server.payment.service.payload.response.PaymentDTO;
import com.server.payment.service.payload.response.PaymentLinkDTO;
import com.server.payment.service.repository.PaymentOrderRepository;
import com.server.payment.service.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PaymentServiceImpl implements PaymentService {
    @Value("${razorpay.webhook.secret}")
    private String webhookSecret;
    private final BookingClient bookingClient;
    private final SalonClient salonClient;
    private final UserClient userClient;
    private final ServiceOfferingClient serviceOfferingClient;
    private final PaymentOrderRepository paymentOrderRepository;
    private final RazorPayConfig razorpayConfig;


    @Override
    public ApiResponse<PaymentLinkDTO> createOrder(Long userId, Long bookingId, PaymentMethod paymentMethod) {
        if (bookingId == null || userId == null || paymentMethod == null) {
            throw new ApiException("Invalid input parameters", HttpStatus.BAD_REQUEST);

        }
        if (paymentOrderRepository.existsByBookingIdAndStatus(bookingId, PaymentOrderStatus.CONFIRMED)) {
            throw new ApiException("Payment already completed for this booking", HttpStatus.BAD_REQUEST);
        }
        System.out.println("PaymentServiceImpl.createOrder: userId = " + userId + ", bookingId = " + bookingId + ", paymentMethod = " + paymentMethod);
        BookingDTO bookingDTO = bookingClient.getBookingById(bookingId)
                .getData(); //
        salonClient.getSalonById(bookingDTO.getSaloonId());
        UserDTO userDTO = userClient.getUserById(bookingDTO.getCustomerId())
                .getData();
        ApiResponse<List<ServiceDTO>> services = serviceOfferingClient.getServiceByIds(bookingDTO.getServiceIds());


        PaymentOrder newPaymentOrder = PaymentOrder.builder()
                .userId(userId)
                .amount(services.getData()
                        .stream()
                        .mapToLong(ServiceDTO::getPrice)
                        .sum())
                .paymentMethod(paymentMethod)
                .salonId(bookingDTO.getSaloonId())
                .bookingId(bookingDTO.getId())
                .build();
        PaymentLinkDTO paymentLinkDTO = null;
        if (paymentMethod.equals(PaymentMethod.RAZORPAY)) {
            PaymentLink paymentLink = createRazorPayPaymentLink(userDTO, newPaymentOrder.getAmount(), newPaymentOrder.getId());
            String paymentUrl = paymentLink.get("short_url");
            String paymentUrlId = paymentLink.get("id");
            newPaymentOrder.setPaymentLinkId(paymentUrlId);
            paymentLinkDTO = PaymentLinkDTO.builder()
                    .payment_link_url(paymentUrl)
                    .payment_link_url_id(newPaymentOrder.getPaymentLinkId())
                    .payment_link_type(paymentMethod.name())
                    .build();

        }
        paymentOrderRepository.save(newPaymentOrder);

        return ApiResponse.<PaymentLinkDTO>builder()
                .data(paymentLinkDTO)
                .message("Payment order created successfully")
                .status(HttpStatus.CREATED.value())
                .build();
    }

    @Override
    public ApiResponse<PaymentDTO> getPaymentOrderById(Long id) {
        PaymentOrder paymentOrder = paymentOrderRepository.findById(id)
                .orElseThrow(() -> new ApiException("Payment order not found", HttpStatus.NOT_FOUND));
        return ApiResponse.<PaymentDTO>builder()
                .data(mapToPaymentDTO(paymentOrder))
                .message("Payment order retrieved successfully")
                .status(HttpStatus.OK.value())
                .build();
    }

    @Override
    public ApiResponse<PaymentDTO> getPaymentOrderByPaymentId(String paymentId) {
        PaymentOrder paymentOrder = paymentOrderRepository.findByPaymentLinkId(paymentId)
                .orElseThrow(() -> new ApiException("Payment order not found", HttpStatus.NOT_FOUND));
        return ApiResponse.<PaymentDTO>builder()
                .data(mapToPaymentDTO(paymentOrder))
                .message("Payment order retrieved successfully")
                .status(HttpStatus.OK.value())
                .build();
    }

    @Override
    public PaymentLink createRazorPayPaymentLink(UserDTO userDTO, Long amount, Long orderId) {
        try {
            RazorpayClient razorpayClient = new RazorpayClient(razorpayConfig.getKeyId(), razorpayConfig.getKeySecret());
            JSONObject paymentLinkRequest = new JSONObject();
            paymentLinkRequest.put("amount", amount * 100); // Amount in paise
            paymentLinkRequest.put("currency", "INR");
            paymentLinkRequest.put("description", "Payment for order ID: " + orderId);
            JSONObject customer = new JSONObject();
            customer.put("name", userDTO.getName());
            customer.put("email", userDTO.getEmail());
            paymentLinkRequest.put("customer", customer);
            return razorpayClient.paymentLink.create(paymentLinkRequest);
        } catch (RazorpayException e) {
            throw new ApiException("Failed to create Razorpay payment link: " + e.getDescription(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    public void processPayment(String payload, String signature, String eventId) {
        try {
            if (!Utils.verifySignature(payload, signature, webhookSecret)) {
                throw new ApiException("Invalid webhook signature", HttpStatus.UNAUTHORIZED);
            }
            JSONObject jsonObject = new JSONObject(payload);
            String event = jsonObject.getString("event");
            if (!event.equals("payment_link.paid")) {
                return;
            }
            JSONObject paymentLink = jsonObject.getJSONObject("payload")
                    .getJSONObject("payment_link")
                    .getJSONObject("entity");
            String paymentLinkId = paymentLink.getString("id");
            PaymentOrder paymentOrder = paymentOrderRepository.findByPaymentLinkId(paymentLinkId)
                    .orElseThrow(() -> new ApiException("Payment order not found for payment link ID: " + paymentLinkId, HttpStatus.NOT_FOUND));
            bookingClient.updateBookingStatus(paymentOrder.getBookingId(), BookingStatus.CONFIRMED);
            paymentOrder.setStatus(PaymentOrderStatus.CONFIRMED);
            paymentOrderRepository.save(paymentOrder);
        } catch (RazorpayException e) {
            throw new ApiException("Failed to verify webhook signature: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }


    }

    private PaymentDTO mapToPaymentDTO(PaymentOrder paymentOrder) {
        return PaymentDTO.builder()
                .id(paymentOrder.getId())
                .amount(paymentOrder.getAmount())
                .status(paymentOrder.getStatus())
                .paymentMethod(paymentOrder.getPaymentMethod())
                .paymentLinkId(paymentOrder.getPaymentLinkId())
                .userId(paymentOrder.getUserId())
                .bookingId(paymentOrder.getBookingId())
                .salonId(paymentOrder.getSalonId())
                .build();
    }

}
