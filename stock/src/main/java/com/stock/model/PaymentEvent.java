package com.stock.model;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class PaymentEvent {
    private Long orderId;
    private Long productId;
    private Integer quantity;
}
