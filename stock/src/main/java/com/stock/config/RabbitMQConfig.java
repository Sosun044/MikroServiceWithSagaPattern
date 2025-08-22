package com.stock.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {
    public static final String SAGA_EXCHANGE = "saga.exchange";
    public static final String STOK_QUEUE = "stock.queue";
    public static final String PRODUCT_STOCK_QUEUE = "product.stock.queue";

    @Bean
    public TopicExchange sagaExchange() {
        return new TopicExchange(SAGA_EXCHANGE);
    }
    @Bean
    public Queue stokQueue() {
        return new Queue(STOK_QUEUE);
    }
    @Bean
    public Queue productStockQueue() {
        return new Queue(PRODUCT_STOCK_QUEUE);
    }
    @Bean
    public Binding bindingStokToPayment(Queue stokQueue, TopicExchange sagaExchange) {
        return BindingBuilder.bind(stokQueue).to(sagaExchange).with("payment.stock.*");
    }
    @Bean
    public Binding bindingStokToProduct(Queue stokQueue, TopicExchange sagaExchange) {
        return BindingBuilder.bind(productStockQueue()).to(sagaExchange).with("product.stock.*");
    }

    @Bean
    public MessageConverter jsonMessageConverter() {
        return new Jackson2JsonMessageConverter();
    }


    @Bean
    public RabbitTemplate rabbitTemplate(ConnectionFactory connectionFactory) {
        RabbitTemplate rabbitTemplate = new RabbitTemplate(connectionFactory);
        rabbitTemplate.setMessageConverter(jsonMessageConverter());
        return rabbitTemplate;
    }
}
