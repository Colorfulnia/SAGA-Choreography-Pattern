package com.example.sagaorderservice.config;

import com.example.commondto.event.OrderEvent;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Sinks;

import java.util.function.Supplier;

@Configuration
public class OrderPublisherConfig {

    @Bean
    public Sinks.Many<OrderEvent> orderSinks() {
        return Sinks.many().multicast().onBackpressureBuffer(); // Returns a sink that can be used to publish multiple events
    }

    //This is a supplier that will be consumed by the Spring Cloud Stream
    //The method name will be used in the yml file for spring cloud stream function
    @Bean
    public Supplier<Flux<OrderEvent>> orderEventSupplier(Sinks.Many<OrderEvent> orderSinks) {
        return orderSinks::asFlux; // Flux is a publisher that produces 0 to N values and then completes
    }

    //This method will consume the payment event from the payment service and publish it to the order service
}
