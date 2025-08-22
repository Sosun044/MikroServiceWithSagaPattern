package com.payment.model;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class StockReserveEvent {
    private Long orderId;
    private Long productId;
    private Integer quantity;
    private StokStatus status;
}
