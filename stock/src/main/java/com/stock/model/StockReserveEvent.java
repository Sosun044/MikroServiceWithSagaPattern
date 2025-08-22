package com.stock.model;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class StockReserveEvent {
    private Long orderId;
    private Long productId;
    private Integer quantity;
    private StokStatus status;

}
