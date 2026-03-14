package com.pragma.messaging.infrastructure.config;

import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.QueueBuilder;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    public static final String ORDER_READY_QUEUE = "order.ready.queue";
    public static final String ORDER_READY_DLQ = "order.ready.dlq";

    @Bean
    public Queue orderReadyQueue() {
        return QueueBuilder.durable(ORDER_READY_QUEUE)
                .withArgument("x-dead-letter-exchange", "")
                .withArgument("x-dead-letter-routing-key", ORDER_READY_DLQ)
                .build();
    }

    @Bean
    public Queue orderReadyDlq() {
        return QueueBuilder.durable(ORDER_READY_DLQ).build();
    }

    @Bean
    public MessageConverter jsonMessageConverter() {
        return new Jackson2JsonMessageConverter();
    }
}