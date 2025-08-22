package com.order.service;

import com.order.model.Order;
import com.order.model.OrderStatus;
import com.order.model.PaymentEvent;
import com.order.model.PaymentStatus;
import com.order.repository.OrderRepository;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

import static com.order.config.RabbitMQConfig.ORDER_QUEUE;

@Service
public class PaymentEventListener {

    private final OrderRepository orderRepository;

    public PaymentEventListener(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @RabbitListener(queues = ORDER_QUEUE)
    public void handlePaymentEvent(PaymentEvent paymentEvent) {
        System.out.println("OrderService Received Payment Event: " + paymentEvent.getPaymentStatus());
        if (paymentEvent.getPaymentStatus() == null) {
            System.out.println("Error: OrderId is null in PaymentEvent!");
            return;
        }
        Order order = orderRepository.findById(paymentEvent.getOrderId()).
                orElseThrow(()->
                {
                    paymentEvent.setPaymentStatus(PaymentStatus.FAILED);

                    return new RuntimeException("Order Not Found");
                });

        switch (paymentEvent.getPaymentStatus()) {
            case SUCCESS -> order.setOrderStatus(OrderStatus.COMPLETED);
            case FAILED -> order.setOrderStatus(OrderStatus.CANCELLED);
            default -> throw new RuntimeException("Order Status Not Found");
        }
        order.setTotalAmount(paymentEvent.getTotalAmount());
        orderRepository.save(order);
        System.out.println("Order " + order.getId() + " status updated to: " + order.getOrderStatus());

    }
}
