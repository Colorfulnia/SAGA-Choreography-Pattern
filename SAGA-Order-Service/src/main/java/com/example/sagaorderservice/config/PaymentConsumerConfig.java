package com.example.sagaorderservice.config;

import com.example.commondto.dto.requestDto.OrderRequestDto;
import com.example.commondto.enums.OrderStatus;
import com.example.commondto.enums.PaymentStatus;
import com.example.commondto.event.PaymentEvent;
import com.example.sagaorderservice.entity.Order;
import com.example.sagaorderservice.repository.OrderRepository;
import com.example.sagaorderservice.service.OrderStatusPublisher;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.transaction.Transactional;
import java.util.function.Consumer;

@Configuration
public class PaymentConsumerConfig {

    @Autowired
    private UpdateOrderStatus updateOrderStatus;

    //This is a supplier that will be consumed by the Spring Cloud Stream
    //The method name will be used in the yml file for spring cloud stream function
    @Bean
    public Consumer<PaymentEvent> paymentEventConsumer() {
        //Listen to the payment event topic
        //will check payment status and
        //if the payment status is "COMPLETED", then complete the order
        //if the payment status is "FAILED", then cancel the order
        return paymentEvent -> {
            int orderId = paymentEvent.getPaymentRequestDto().getOrderId();
            PaymentStatus paymentStatus = paymentEvent.getPaymentStatus();
            updateOrderStatus.updateOrderStatus(orderId, order -> order.setPaymentStatus(paymentStatus));
        };
    }

}
