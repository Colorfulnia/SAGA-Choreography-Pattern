package com.example.sagapaymentservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@SpringBootApplication
@EnableTransactionManagement
public class SagaPaymentServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(SagaPaymentServiceApplication.class, args);
    }

}
