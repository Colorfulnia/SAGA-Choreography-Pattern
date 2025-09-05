package com.example.sagapaymentservice.service;

import com.example.commondto.dto.requestDto.OrderRequestDto;
import com.example.commondto.dto.requestDto.PaymentRequestDto;
import com.example.commondto.enums.PaymentStatus;
import com.example.commondto.event.OrderEvent;
import com.example.commondto.event.PaymentEvent;
import com.example.sagapaymentservice.entity.UserBalance;
import com.example.sagapaymentservice.entity.UserTransaction;
import com.example.sagapaymentservice.repository.UserBalanceRepository;
import com.example.sagapaymentservice.repository.UserTransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Service
public class UserBalanceService {

    private final UserBalanceRepository userBalanceRepository;

    @Autowired
    private UserTransactionRepository userTransactionRepository;

    @Autowired
    public UserBalanceService(UserBalanceRepository userBalanceRepository) {
        this.userBalanceRepository = userBalanceRepository;
    }

    //This method will be called when the application starts
    //It will create 5 users with 1000 balance each
    //This is just for testing purposes
    public void initUserBalance(){
        userBalanceRepository.saveAll(Stream.of(
                new UserBalance(1, 500),
                new UserBalance(2, 2000),
                new UserBalance(3, 0),
                new UserBalance(4, 20000),
                new UserBalance(5, 100)
        ).collect(Collectors.toList()));
    }
    @Transactional
    public PaymentEvent newOrderEvent(OrderEvent orderEvent) {
        OrderRequestDto orderRequestDto = orderEvent.getOrderRequestDto();

        PaymentRequestDto paymentRequestDto = new PaymentRequestDto(orderRequestDto.getOrderId(),
                orderRequestDto.getUserId(), orderRequestDto.getAmount());

        return userBalanceRepository.findById(orderRequestDto.getUserId())
                .filter(ub -> ub.getBalance() > orderRequestDto.getAmount())
                .map(ub -> {
                    ub.setBalance(ub.getBalance() - orderRequestDto.getAmount());
                    userTransactionRepository.save(new UserTransaction(orderRequestDto.getOrderId(), orderRequestDto.getUserId(), orderRequestDto.getAmount()));
                    return new PaymentEvent(paymentRequestDto, PaymentStatus.PAYMENT_COMPLETED);
                }).orElse(new PaymentEvent(paymentRequestDto, PaymentStatus.PAYMENT_FAILED));

    }

    @Transactional
    public void cancelOrderEvent(OrderEvent orderEvent) {

        userTransactionRepository.findById(orderEvent.getOrderRequestDto().getOrderId())
                .ifPresent(ut->{
                    userTransactionRepository.delete(ut);
                    userTransactionRepository.findById(ut.getUserId())
                            .ifPresent(ub->ub.setAmount(ub.getAmount()+ut.getAmount()));
                });
    }
}
