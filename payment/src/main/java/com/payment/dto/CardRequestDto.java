package com.payment.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.Date;

@Getter
@Setter
public class CardRequestDto {


    private String name;
    private String cardNumber;
    private String cvv;
    private LocalDate expiryDate;
    private String cardType;


}
