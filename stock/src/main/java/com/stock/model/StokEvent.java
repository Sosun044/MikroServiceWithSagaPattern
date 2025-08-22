package com.stock.model;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class StokEvent {
    private Long orderId;
    private StokStatus status;
}
