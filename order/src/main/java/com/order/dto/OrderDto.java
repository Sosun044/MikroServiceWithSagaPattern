package com.order.dto;

import com.order.model.OrderStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class OrderDto {

    private Long id;

    private Long customerId;

    private BigDecimal totalAmount;

    private LocalDateTime orderDate;

    private OrderStatus status;

    private List<ItemDto> items;
}
