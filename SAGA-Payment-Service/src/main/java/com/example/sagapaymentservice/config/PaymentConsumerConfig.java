package com.example.sagapaymentservice.config;

import com.example.commondto.enums.OrderStatus;
import com.example.commondto.event.OrderEvent;
import com.example.commondto.event.PaymentEvent;
import com.example.sagapaymentservice.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.function.Function;


//Consumes the event from the order service and produces a payment event if the order is valid
//The return type is a function which will be consumed by the Spring Cloud Stream
@Configuration
public class PaymentConsumerConfig {

    @Autowired
    private PaymentService paymentService;
    @Bean
    public Function<Flux<OrderEvent>, Flux<PaymentEvent>> paymentProcessor(){
        return orderEventFlux -> orderEventFlux
                .flatMap(this::processPayment);
    }

    private Mono<PaymentEvent> processPayment(OrderEvent orderEvent){
        //get userId
        //check the balance
        //if balance is sufficient, then payment completed and deduct the amount from the balance
        //if balance is insufficient, then payment failed
        //return the payment event
        if(OrderStatus.ORDER_CREATED.equals(orderEvent.getOrderStatus())) {
            return Mono.fromSupplier(() -> this.paymentService.newOrderEvent(orderEvent));
        }
        else
            return Mono.fromRunnable(() -> this.paymentService.cancelOrderEvent(orderEvent)); //Cancel method returns void so runnable
    } //Mono is a publisher that produces 0 or 1 value and then completes

}
