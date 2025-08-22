package com.payment.service;

import com.payment.model.*;
import com.payment.repository.PaymentRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

import static com.payment.config.RabbitMQConfig.PAYMENT_QUEUE;
import static com.payment.config.RabbitMQConfig.PAYMENT_STOK_QUEUE;

@Slf4j
@Service
public class OrderEventListener {

    private final PaymentRepository paymentRepository;
    private final PaymentProducer paymentProducer;

    public OrderEventListener(PaymentRepository paymentRepository, PaymentProducer paymentProducer) {
        this.paymentRepository = paymentRepository;
        this.paymentProducer = paymentProducer;
    }
    @RabbitListener(queues = PAYMENT_QUEUE)
    public void handlOrderEvent(OrderEvent orderEvent) {
        log.info("Received Order Event: " + orderEvent);
        Payment payment = new Payment();
        payment.setOrderId(orderEvent.getOrderId());
        payment.setAmount(orderEvent.getTotalAmount());
        payment.setStatus(PaymentStatus.PENDING);
        paymentRepository.save(payment);

        log.info("Payment kaydedildi " + payment.getId() + " status updated to: " + payment.getStatus());
        try {
            for (ItemDto itemDto : orderEvent.getItems()) {
                StockReserveEvent stockReserveEvent = new StockReserveEvent();
                stockReserveEvent.setOrderId(payment.getOrderId());
                stockReserveEvent.setQuantity(itemDto.getQuantity());
                stockReserveEvent.setProductId(itemDto.getProductId());
                log.info("Sending Stock Reserve Event to " + stockReserveEvent);
                paymentProducer.sendPaymentEventToStok(stockReserveEvent);

                log.info("PaymentEvent stok servisini tetikledi:" + orderEvent.getOrderId() + " status updated to: " + payment.getStatus());

                if (stockReserveEvent.getProductId() == null || stockReserveEvent.getQuantity() == null) {
                    log.error("Error: ProductId or Quantity is null in StockReserveEvent!");
                }
            }
        } catch (Exception e) {
            log.error("Error processing order items: ", e);
        }
    }


    @RabbitListener(queues = PAYMENT_STOK_QUEUE)
    public void handleStokEvent(StockReserveEvent stokEvent) {
        log.info("STOK EVENT RECEIVED ");
        log.info("OrderId: " + stokEvent.getOrderId());
        log.info("ProductId: " + stokEvent.getProductId());
        log.info("Quantity: " + stokEvent.getQuantity());
        log.info("Status: " + stokEvent.getStatus());
        log.info("Event Source: " + stokEvent.toString());
        System.out.println("Received Stok Event: " + stokEvent);

        if (stokEvent.getProductId() == null) {
            log.error("Product Id is null");
            return;
        }
        Payment payment = paymentRepository.findByOrderId(stokEvent.getOrderId())
                .orElseThrow(() -> {

                    if (paymentRepository.findByOrderId(stokEvent.getOrderId()).isEmpty()) {
                        throw new RuntimeException("Payment not found for OrderId: " + stokEvent.getOrderId());
                    }
                    return new RuntimeException("Unexpected error occurred");
                });

        if (stokEvent.getStatus() == StokStatus.RESERVED) {
            payment.setStatus(PaymentStatus.SUCCESS);
            paymentRepository.save(payment);
            log.info("payment status güncellendi" +  payment.getStatus());
        }
        else {
            payment.setStatus(PaymentStatus.FAILED);
            log.info("payment status güncellendi" +  payment.getStatus());
        }

        PaymentEvent paymentEvent = new PaymentEvent(
                payment.getOrderId(),
                payment.getStatus(),payment.getAmount()
        );
        paymentProducer.sendPaymentEvent(paymentEvent);
        System.out.println("PaymentService sent PaymentEvent: " + paymentEvent);

    }

}
