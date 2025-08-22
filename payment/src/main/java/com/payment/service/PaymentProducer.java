package com.payment.service;

import com.payment.model.PaymentEvent;
import com.payment.model.StockReserveEvent;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

import static com.payment.config.RabbitMQConfig.SAGA_EXCHANGE;

@Service
public class PaymentProducer {

    private final RabbitTemplate rabbitTemplate;

    public PaymentProducer(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void sendPaymentEvent(PaymentEvent paymentEvent) {
        String routingKey = "payment.order." + paymentEvent.getPaymentStatus().name().toLowerCase();
        rabbitTemplate.convertAndSend(SAGA_EXCHANGE,routingKey,paymentEvent);
        System.out.println("Payment event sent: " + routingKey + " | " + paymentEvent);
    }

    public void sendPaymentEventToStok(StockReserveEvent stokEvent) {
        String routingKey = "payment.stock." + stokEvent.getProductId();
        rabbitTemplate.convertAndSend(SAGA_EXCHANGE,routingKey,stokEvent);
        System.out.println("Payment event sent: " + routingKey + " | " + stokEvent);
    }
}
