package com.example.sagaorderservice.service;

import com.example.commondto.dto.requestDto.OrderRequestDto;
import com.example.commondto.enums.OrderStatus;
import com.example.sagaorderservice.entity.Order;
import com.example.sagaorderservice.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository; //Order repository

    private final OrderStatusPublisher orderStatusPublisher; //Kafka publisher

    @Autowired
    public OrderService(OrderRepository orderRepository, OrderStatusPublisher orderStatusPublisher) {
        this.orderRepository = orderRepository;
        this.orderStatusPublisher = orderStatusPublisher;
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }


    @Transactional //Making sure that the order is created in the database and the event is published
    public Order createOrder(OrderRequestDto orderRequestDto) {
        Order order = orderRepository.save(convertDtoToEntity(orderRequestDto)); // Convert the OrderRequestDto to Order entity and save it to the database
        orderRequestDto.setOrderId(order.getOrderId()); // set the order id to the order request dto

        //Produce Kafka event with the status ORDER_CREATED
        orderStatusPublisher.publishOrderEvent(orderRequestDto, OrderStatus.ORDER_CREATED);

        return order;//Return the order entity
    }


    //Helper method to convert OrderRequestDto to Order entity
    private Order convertDtoToEntity(OrderRequestDto orderRequestDto) {
        Order order = new Order();
        order.setProductId(orderRequestDto.getProductId());
        order.setAmount(orderRequestDto.getAmount());
        order.setOrderId(orderRequestDto.getOrderId());
        order.setOrderStatus(OrderStatus.ORDER_CREATED);
        order.setUserId(orderRequestDto.getUserId());
        return order;
    }
}
