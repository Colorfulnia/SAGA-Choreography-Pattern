package com.example.sagaorderservice.config;

import com.example.commondto.dto.requestDto.OrderRequestDto;
import com.example.commondto.enums.OrderStatus;
import com.example.commondto.enums.PaymentStatus;
import com.example.sagaorderservice.entity.Order;
import com.example.sagaorderservice.repository.OrderRepository;
import com.example.sagaorderservice.service.OrderStatusPublisher;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;

import javax.transaction.Transactional;
import java.util.function.Consumer;

@Configuration
public class UpdateOrderStatus {

    @Autowired
    private OrderRepository orderRepository;
    @Autowired
    private OrderStatusPublisher orderStatusPublisher;
    @Transactional
    public void updateOrderStatus(int id, Consumer<Order> consumer) {
        orderRepository.findById(id).ifPresent(consumer.andThen(this::updateOrder));
    } //This method will check if the order exists and call the updateOrder method to try to update the order status
    public void updateOrder(Order order) {
        boolean isPaymentComplete = PaymentStatus.PAYMENT_COMPLETED.equals(order.getPaymentStatus());
        OrderStatus orderStatus = isPaymentComplete ? OrderStatus.ORDER_COMPLETED : OrderStatus.ORDER_CANCELLED;
        order.setOrderStatus(orderStatus);
        if(!isPaymentComplete) {
            orderStatusPublisher.publishOrderEvent(convertEntityToDto(order), orderStatus);
        }
    } //This method will check if the payment is complete and update the order status accordingly and publish the order event
    private OrderRequestDto convertEntityToDto(Order order) {
        OrderRequestDto orderRequestDto = new OrderRequestDto();
        orderRequestDto.setOrderId(order.getOrderId());
        orderRequestDto.setProductId(order.getProductId());
        orderRequestDto.setAmount(order.getAmount());
        return orderRequestDto;
    } //This is a helper method that will convert the order entity to a dto
}
