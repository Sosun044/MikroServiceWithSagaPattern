package com.order.model;

import com.order.dto.ItemDto;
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
    private OrderStatus orderStatus;
    private BigDecimal totalAmount;
    private List<ItemDto>  items;
}
