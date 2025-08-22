package com.order.service.impl;

import com.order.dto.OrderDto;
import com.order.dto.OrderRequestDto;
import com.order.mapper.ItemMapper;
import com.order.mapper.OrderMapper;
import com.order.model.Item;
import com.order.model.Order;
import com.order.model.OrderEvent;
import com.order.model.OrderStatus;
import com.order.repository.ItemRepository;
import com.order.repository.OrderRepository;
import com.order.service.IOrderService;
import com.order.service.OrderProducer;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
@Slf4j
public class OrderServiceImpl implements IOrderService {
    private final OrderRepository orderRepository;
    private final ItemRepository itemRepository;
    private final OrderMapper orderMapper;
    private final ItemMapper itemMapper;
    private final OrderProducer orderProducer;

    public OrderServiceImpl(OrderRepository orderRepository, ItemRepository itemRepository, OrderMapper orderMapper, ItemMapper itemMapper, OrderProducer orderProducer) {
        this.orderRepository = orderRepository;
        this.itemRepository = itemRepository;
        this.orderMapper = orderMapper;
        this.itemMapper = itemMapper;
        this.orderProducer = orderProducer;
    }

    @Transactional
    @Override
    public OrderDto createOrder( OrderRequestDto orderRequestDto) {
        Order order =  orderMapper.toEntity(orderRequestDto);
        List<Item> items = orderRequestDto.getItems().stream()
                .map(itemDto -> {
                    Item item = new Item();
                    item.setProductId(itemDto.getProductId());
                    item.setQuantity(itemDto.getQuantity());
                    item.setPrice(itemDto.getPrice());
                    item.setOrder(order);
                    return item;
                }).toList();
        log.info("item ler eklendi: {}", items);
        order.setItems(items);
        order.setOrderStatus(OrderStatus.PENDING);
        BigDecimal total = items.stream()
                .map(i ->i.getPrice().multiply(BigDecimal.valueOf(i.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        order.setTotalAmount(total);
        Order newOrder = orderRepository.save(order);
        log.info("order eklendi: {}", newOrder);
        OrderEvent orderEvent = new OrderEvent(
                newOrder.getId(),
                newOrder.getOrderStatus(),
                newOrder.getTotalAmount(),items.stream().map(
                itemMapper::toDto
        ).toList()
        );
        log.info("orderEvent eklendi: {}", orderEvent);
        orderProducer.sendOrderEvent(orderEvent);
        log.info("order paymenta event yolladı: {}", newOrder);
        return  orderMapper.toDto(newOrder);
    }

    @Override
    public OrderDto findById(Long id) {
        Order order = orderRepository.findById(id).orElseThrow(()->new RuntimeException("order not found"));
        return orderMapper.toDto(order);
    }

    @Override
    public List<OrderDto> findAll() {
        List<Order> orders = orderRepository.findAll();
        return orders.stream().map(orderMapper::toDto).toList();
    }

    @Override
    public OrderDto updateOrder(Long id, OrderRequestDto orderRequestDto) {
        return null;
    }

    @Override
    public void cancelById(Long id) {
        Order order = orderRepository.findById(id).orElseThrow(()->new RuntimeException("order not found"));
        orderRepository.delete(order);
    }
}
