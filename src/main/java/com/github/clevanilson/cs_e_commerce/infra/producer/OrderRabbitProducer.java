package com.github.clevanilson.cs_e_commerce.infra.producer;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.github.clevanilson.cs_e_commerce.application.producer.OrderProducer;
import com.github.clevanilson.cs_e_commerce.domain.dto.OrderOutput;

@Component 
public class OrderRabbitProducer implements OrderProducer {
    @Value ("${api.queue.order.name}")
    private  String orderQueueName;
    private final RabbitTemplate rabbitTemplate;

    public OrderRabbitProducer(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void sendOrder(OrderOutput order) {
        rabbitTemplate.convertAndSend(orderQueueName, order);
    }
}
