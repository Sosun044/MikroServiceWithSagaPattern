package com.order.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

import static com.order.config.RabbitMQConfig.PRODUCT_STOCK_QUEUE;

@Service
@Slf4j
public class StockEventListener {


    @RabbitListener(queues = PRODUCT_STOCK_QUEUE)
    public void handleStockEvent(){
        log.info("Stock Event Received");
    }


}
