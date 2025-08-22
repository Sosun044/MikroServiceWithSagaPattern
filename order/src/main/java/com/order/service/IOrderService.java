package com.order.service;

import com.order.dto.OrderDto;
import com.order.dto.OrderRequestDto;

import java.util.List;

public interface IOrderService {

    public OrderDto createOrder(OrderRequestDto orderRequestDto);
    public OrderDto findById(Long id);
    public List<OrderDto>  findAll();
    public OrderDto updateOrder(Long id, OrderRequestDto orderRequestDto);
    public void cancelById(Long id);

}
