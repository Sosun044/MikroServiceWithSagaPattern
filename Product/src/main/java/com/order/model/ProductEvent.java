package com.order.model;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class ProductEvent {
    private Long productId;
    private Integer quantity;
    private ProductStatus productStatus;
}
