package com.stock.service;

import com.stock.model.*;
import com.stock.repository.StokRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

import java.util.Optional;

import static com.stock.config.RabbitMQConfig.PRODUCT_STOCK_QUEUE;
import static com.stock.config.RabbitMQConfig.STOK_QUEUE;

@Slf4j
@Service
public class PaymentEventListener {

    private final StokRepository stokRepository;
    private final StokProducer stokProducer;

    public PaymentEventListener(StokRepository stokRepository, StokProducer stokProducer) {
        this.stokRepository = stokRepository;
        this.stokProducer = stokProducer;
    }

    @RabbitListener(queues = STOK_QUEUE)
    public void handlePaymentEvent(StockReserveEvent event) {
        System.out.println("Received Stok Event: " + event);

    if (event.getProductId() == null){
        log.error("Product Id is null");
        return;
    }

        Stok stok = stokRepository.findStokByProductId(event.getProductId())
                .orElseThrow(() -> new RuntimeException("Stok Not Found"));

//burası da tamam
        if (stok.getQuantity() < event.getQuantity()) {
            stok.setStatus(StokStatus.FAILED);
            log.error("Product Quantity Not Enough");
            stokRepository.save(stok);
            event.setStatus(StokStatus.FAILED);
            stokProducer.sendStockEvent(new StockReserveEvent(event.getOrderId(), event.getProductId(), event.getQuantity(),event.getStatus()));

        }else if (stok.getQuantity() > event.getQuantity()) {
            stok.setQuantity(stok.getQuantity() - event.getQuantity());
            stok.setStatus(StokStatus.RESERVED);
            stokRepository.save(stok);
            log.info("payment stok güncellendi" + stok.getQuantity());
            event.setStatus(StokStatus.RESERVED);
            stokProducer.sendStockEvent(new StockReserveEvent(event.getOrderId(), event.getProductId(), event.getQuantity(),event.getStatus()));
        }

    }
    @RabbitListener(queues = PRODUCT_STOCK_QUEUE)
    public void handleProductEvent(ProductEvent event) {
        log.info("Received Stok Event: {}", event);

        if (event.getProductId() == null) {
            log.error("Product Id is null in ProductEvent");
            return;
        }


        Optional<Stok> stokOpt = stokRepository.findStokByProductId(event.getProductId());
        if (stokOpt.isPresent()) {
            Stok stok = stokOpt.get();
            stok.setQuantity(stok.getQuantity() + event.getQuantity());
            log.info("Stock updated for productId: {}. New quantity: {}", event.getProductId(), stok.getQuantity());
        } else {
            Stok newStok = new Stok();
            newStok.setProductId(event.getProductId());
            newStok.setQuantity(event.getQuantity());
            stokRepository.save(newStok);
            log.info("New stock entry created for productId: {} with quantity: {}", event.getProductId(), event.getQuantity());
        }
    }
}