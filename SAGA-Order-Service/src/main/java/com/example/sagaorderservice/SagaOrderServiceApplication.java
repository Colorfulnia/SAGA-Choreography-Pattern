package com.example.sagaorderservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@SpringBootApplication
@EnableTransactionManagement
public class SagaOrderServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(SagaOrderServiceApplication.class, args);
    }

}
