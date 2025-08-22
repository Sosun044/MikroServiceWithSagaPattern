package com.order.controller;

import com.order.dto.OrderDto;
import com.order.dto.OrderRequestDto;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface IOrderController {
    public ResponseEntity<OrderDto> createOrder(OrderRequestDto orderRequestDto);
    public OrderDto findById(Long id);
    public List<OrderDto> findAll();
    public OrderDto updateOrder(Long id, OrderRequestDto orderRequestDto);
    public void cancelById(Long id);
}
