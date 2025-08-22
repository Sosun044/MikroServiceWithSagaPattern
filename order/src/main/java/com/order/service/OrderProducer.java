package com.order.service;

import com.order.model.OrderEvent;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

import static com.order.config.RabbitMQConfig.SAGA_EXCHANGE;

@Service
public class OrderProducer {

    private final RabbitTemplate rabbitTemplate;

    public OrderProducer(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void sendOrderEvent(OrderEvent orderEvent) {
        String routingKey = "order."+ orderEvent.getOrderStatus().name().toLowerCase();
        rabbitTemplate.convertAndSend(SAGA_EXCHANGE,routingKey,orderEvent);
        System.out.println("Order event sent: " + routingKey + " | " + orderEvent);
    }
}
