package com.payment.mapper;

import com.payment.dto.PaymentDto;
import com.payment.dto.PaymentRequestDto;
import com.payment.model.Payment;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring", uses = {CardMapper.class})
public interface PaymentMapper {

    public Payment toEntity(PaymentRequestDto paymentRequestDto);

    public PaymentDto toDto(Payment payment);

}
