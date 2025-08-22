package com.order.mapper;

import com.order.dto.OrderDto;
import com.order.dto.OrderRequestDto;
import com.order.model.Order;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring",uses = {ItemMapper.class})
public interface OrderMapper {
    public Order toEntity( OrderRequestDto orderRequestDto);

    public OrderDto toDto(Order order);
}
