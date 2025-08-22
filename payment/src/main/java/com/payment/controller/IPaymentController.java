package com.payment.controller;

import com.payment.dto.PaymentDto;
import com.payment.dto.PaymentRequestDto;
import com.payment.model.PaymentStatus;

import java.util.List;

public interface IPaymentController {
    public PaymentDto createPayment(PaymentRequestDto paymentRequestDto);
    public PaymentDto updatePayment(Long id, PaymentRequestDto paymentRequestDto);
    public PaymentDto findPaymentById(Long id);
    public PaymentDto updatePaymentStatus(Long id, PaymentStatus status);
    public List<PaymentDto> findAllPayment();
    public void CancelPayment(Long id);
}
