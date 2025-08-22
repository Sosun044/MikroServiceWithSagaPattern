package com.stock.service;

import com.stock.model.StockReserveEvent;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

import static com.stock.config.RabbitMQConfig.SAGA_EXCHANGE;

@Service
public class StokProducer {

    private final RabbitTemplate rabbitTemplate;

    public StokProducer(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void sendStockEvent(StockReserveEvent stokEvent) {
        String routingKey = "stock." + stokEvent.getStatus().name().toLowerCase();
        rabbitTemplate.convertAndSend(SAGA_EXCHANGE,routingKey,stokEvent);
        System.out.println("Stok event sent: " + routingKey + " | " + stokEvent);
    }
}
