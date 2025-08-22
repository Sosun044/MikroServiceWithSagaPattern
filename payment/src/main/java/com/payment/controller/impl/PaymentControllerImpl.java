package com.payment.controller.impl;

import com.payment.controller.IPaymentController;
import com.payment.dto.PaymentDto;
import com.payment.dto.PaymentRequestDto;
import com.payment.model.PaymentStatus;
import com.payment.service.IPaymentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("rest/api/payment")
public class PaymentControllerImpl implements IPaymentController {
    private final IPaymentService paymentService;

    public PaymentControllerImpl(IPaymentService paymentService) {
        this.paymentService = paymentService;
    }
    @PostMapping("/create")
    @Override
    public PaymentDto createPayment(@RequestBody PaymentRequestDto paymentRequestDto) {
        return paymentService.createPayment(paymentRequestDto);
    }
    @PutMapping("/update/{id}")
    @Override
    public PaymentDto updatePayment(@PathVariable Long id,@RequestBody PaymentRequestDto paymentRequestDto) {
        return paymentService.updatePayment(id,paymentRequestDto);
    }
    @GetMapping("/find/{id}")
    @Override
    public PaymentDto findPaymentById(@PathVariable Long id) {
        return paymentService.findPaymentById(id);
    }
    @PutMapping("/update/{id}/status")
    @Override
    public PaymentDto updatePaymentStatus(@PathVariable Long id,@RequestParam PaymentStatus status) {
        return paymentService.updatePaymentStatus(id,status);
    }

    @GetMapping("/list")
    @Override
    public List<PaymentDto> findAllPayment() {
        return paymentService.findAllPayment();
    }
    @DeleteMapping("/delete/{id}")
    @Override
    public void CancelPayment(@PathVariable Long id) {
        paymentService.CancelPayment(id);
    }
}
