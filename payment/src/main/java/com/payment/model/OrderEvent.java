package com.payment.model;

import lombok.*;

import java.math.BigDecimal;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class OrderEvent {

    private Long orderId;

    private String orderStatus;

    private BigDecimal totalAmount;

    private List<ItemDto> items;



}
