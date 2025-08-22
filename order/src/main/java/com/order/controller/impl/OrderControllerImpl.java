package com.order.controller.impl;

import com.order.controller.IOrderController;
import com.order.dto.OrderDto;
import com.order.dto.OrderRequestDto;
import com.order.model.Order;
import com.order.service.IOrderService;
import com.order.service.OrderProducer;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/rest/api/order")
public class OrderControllerImpl implements IOrderController {
    private final IOrderService orderService;

    public OrderControllerImpl(IOrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping("/create")
    @Override
    public ResponseEntity<OrderDto> createOrder(@RequestBody OrderRequestDto orderRequestDto) {
        OrderDto order = orderService.createOrder(orderRequestDto);
        return ResponseEntity.ok(order);
    }

    @GetMapping("/find/{id}")
    @Override
    public OrderDto findById(@PathVariable Long id) {
        return orderService.findById(id);
    }

    @GetMapping("/list")
    @Override
    public List<OrderDto> findAll() {
        return orderService.findAll();
    }

    @Override
    public OrderDto updateOrder(Long id, OrderRequestDto orderRequestDto) {
        return null;
    }

    @DeleteMapping("/delete/{id}")
    @Override
    public void cancelById(@PathVariable Long id) {
        orderService.cancelById(id);
    }
}
