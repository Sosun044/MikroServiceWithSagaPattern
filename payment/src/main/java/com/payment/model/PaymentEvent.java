package com.payment.model;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class PaymentEvent {
    private Long orderId;

    private PaymentStatus paymentStatus;

    private BigDecimal totalAmount;
}
