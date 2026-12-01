package com.github.clevanilson.cs_e_commerce.application.producer;

import com.github.clevanilson.cs_e_commerce.domain.dto.OrderOutput;

public interface OrderProducer {
    void sendOrder(OrderOutput order);
}
