package com.github.clevanilson.cs_e_commerce.config;

import org.springframework.amqp.core.Queue;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration 
public class RabbitMQConfig {
    @Value ("${api.queue.order.name}")
    private String orderQueueName;

    @Bean 
    public Queue orderQueue() {
        return new Queue(orderQueueName, true);
    }

    @Bean 
    public JacksonJsonMessageConverter jsonMessageConverter() {
        return new JacksonJsonMessageConverter();
    }
}
