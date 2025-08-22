package com.payment.model;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class StokEvent {
    private Long orderId;

    private StokStatus status;

    private Long productId;
}
