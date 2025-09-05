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

import javax.transaction.Transactional;

@Service
public class PaymentService {

    private final UserBalanceRepository userBalanceRepository;
    private final UserTransactionRepository userTransactionRepository;

    @Autowired
    public PaymentService(UserBalanceRepository userBalanceRepository, UserTransactionRepository userTransactionRepository) {
        this.userBalanceRepository = userBalanceRepository;
        this.userTransactionRepository = userTransactionRepository;
    }


    /*
    //get userId
    //check the balance
    //if balance is sufficient, then payment completed and deduct the amount from the balance
    //if balance is insufficient, then payment failed
    //return the payment event
     */
    @Transactional
    public PaymentEvent newOrderEvent(OrderEvent orderEvent){
        OrderRequestDto orderRequestDto = orderEvent.getOrderRequestDto();
        PaymentRequestDto paymentRequestDto = new PaymentRequestDto(orderRequestDto.getUserId(), orderRequestDto.getOrderId(), orderRequestDto.getAmount());
        return userBalanceRepository.findById(orderRequestDto.getUserId())
                .filter(balance -> balance.getBalance() >= orderRequestDto.getAmount())
                .map(balance -> {
                    balance.setBalance(balance.getBalance() - orderRequestDto.getAmount());
                    userTransactionRepository.save(new UserTransaction(orderRequestDto.getUserId(), orderRequestDto.getOrderId(), orderRequestDto.getAmount()));
                    return new PaymentEvent(paymentRequestDto, PaymentStatus.PAYMENT_COMPLETED);
                }).orElse(new PaymentEvent(paymentRequestDto, PaymentStatus.PAYMENT_FAILED));
    }

    @Transactional
    public void cancelOrderEvent(OrderEvent orderEvent){
        userTransactionRepository.findById(orderEvent.getOrderRequestDto().getOrderId())
                .ifPresent(userTransaction ->{
                    userTransactionRepository.delete(userTransaction);
                    userTransactionRepository.findById(userTransaction.getUserId())
                            .ifPresent(userBalance -> userBalance.setAmount(userBalance.getAmount() + userTransaction.getAmount()));
                });
    }
}
