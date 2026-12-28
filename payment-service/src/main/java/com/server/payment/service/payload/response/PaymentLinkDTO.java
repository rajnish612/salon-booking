package com.server.payment.service.payload.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PaymentLinkDTO {
    private String payment_link_url;
    private String payment_link_url_id;
    private String payment_link_type;
}
