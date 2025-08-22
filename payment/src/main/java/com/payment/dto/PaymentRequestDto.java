package com.payment.dto;

import com.payment.model.PaymentStatus;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class PaymentRequestDto {
    private Long cardId;
    private Long orderId;

    private BigDecimal amount;



}
