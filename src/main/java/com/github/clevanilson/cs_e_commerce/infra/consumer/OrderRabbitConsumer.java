package com.github.clevanilson.cs_e_commerce.infra.consumer;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import com.github.clevanilson.cs_e_commerce.domain.dto.OrderOutput;

@Component 
public class OrderRabbitConsumer {
    @RabbitListener(queues = "${api.queue.order.name}")
    public void receiveOrder(OrderOutput order) {
        System.out.println("Received order: " + order.id());
    }
    
}
