package com.payment.service.impl;

import com.payment.dto.CardDto;
import com.payment.dto.PaymentDto;
import com.payment.dto.PaymentRequestDto;
import com.payment.mapper.CardMapper;
import com.payment.mapper.PaymentMapper;
import com.payment.model.Card;
import com.payment.model.Payment;
import com.payment.model.PaymentStatus;
import com.payment.repository.CardRepository;
import com.payment.repository.PaymentRepository;
import com.payment.service.IPaymentService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PaymentServiceImpl implements IPaymentService {
    private final PaymentRepository paymentRepository;
    private final PaymentMapper paymentMapper;
    private final CardRepository cardRepository;
    private final CardMapper cardMapper;

    public PaymentServiceImpl(PaymentRepository paymentRepository, PaymentMapper paymentMapper, CardRepository cardRepository, CardMapper cardMapper) {
        this.paymentRepository = paymentRepository;
        this.paymentMapper = paymentMapper;
        this.cardRepository = cardRepository;
        this.cardMapper = cardMapper;
    }

    @Override
    public PaymentDto createPayment(PaymentRequestDto paymentRequestDto) {

        Card card = cardRepository.findById(paymentRequestDto.getCardId())
                .orElseThrow(() -> new RuntimeException("Card Not Found"));


        Payment payment = paymentMapper.toEntity(paymentRequestDto);
        payment.setCard(card);
        payment.setOrderId(paymentRequestDto.getOrderId()); // 🔹 sipariş ile bağ kur
        payment.setStatus(PaymentStatus.PENDING);

        payment = paymentRepository.save(payment);

        return paymentMapper.toDto(payment);
    }


    @Override
    public PaymentDto updatePayment(Long id,PaymentRequestDto paymentRequestDto) {
        Payment payment = paymentRepository.findById(id).orElseThrow(() -> new RuntimeException("Payment not found"));
        payment.setAmount(paymentRequestDto.getAmount());
        Payment updatedPayment = paymentRepository.save(payment);
        return paymentMapper.toDto(updatedPayment);
    }

    @Override
    public PaymentDto findPaymentById(Long id) {
        Payment payment = paymentRepository.findById(id).orElseThrow(() -> new RuntimeException("Payment not found"));
        return paymentMapper.toDto(payment);
    }

    @Override
    public PaymentDto updatePaymentStatus(Long id, PaymentStatus status) {
        Payment payment = paymentRepository.findById(id).orElseThrow(() -> new RuntimeException("Payment not found"));
        payment.setStatus(status);
        Payment updatedPayment = paymentRepository.save(payment);
        return paymentMapper.toDto(updatedPayment);
    }

    @Override
    public List<PaymentDto> findAllPayment() {
        List<Payment> payments = paymentRepository.findAll();
        return payments.stream().map(paymentMapper::toDto).toList();
    }

    @Override
    public void CancelPayment(Long id) {
        Payment payment = paymentRepository.findById(id).orElseThrow(() -> new RuntimeException("Payment not found"));
        paymentRepository.delete(payment);
    }
}

