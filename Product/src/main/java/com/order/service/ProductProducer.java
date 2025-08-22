package com.order.service;

import com.order.model.ProductEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

import static com.order.config.RabbitMQConfig.SAGA_EXCHANGE;

@Service
@Slf4j
public class ProductProducer {

    private final RabbitTemplate rabbitTemplate;

    public ProductProducer(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }


    public void sendEventProductToStock(ProductEvent productEvent) {
        String routingKey = "product.stock." + productEvent.getProductId();
        rabbitTemplate.convertAndSend(SAGA_EXCHANGE,routingKey,productEvent);
        log.info("Sending product event to stock", productEvent);
    }
}
