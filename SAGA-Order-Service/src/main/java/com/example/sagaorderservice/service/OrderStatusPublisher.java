package com.example.sagaorderservice.service;

import com.example.commondto.dto.requestDto.OrderRequestDto;
import com.example.commondto.enums.OrderStatus;
import com.example.commondto.event.OrderEvent;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Sinks;

@Service

public class OrderStatusPublisher {

    @Autowired
    private Sinks.Many<OrderEvent> orderSinks; // Create a sink to store the OrderEvent


    public void publishOrderEvent(OrderRequestDto orderRequestDto, OrderStatus orderStatus) {
        OrderEvent orderEvent = new OrderEvent(orderRequestDto, orderStatus); // Create a new OrderEvent with the dto and status
        orderSinks.tryEmitNext(orderEvent); // Publish the OrderEvent to the sink
    }
}
