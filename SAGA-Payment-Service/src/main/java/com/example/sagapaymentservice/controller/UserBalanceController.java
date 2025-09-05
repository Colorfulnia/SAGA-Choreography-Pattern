package com.example.sagapaymentservice.controller;

import com.example.sagapaymentservice.service.UserBalanceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/userBalance")
public class UserBalanceController {

    private final UserBalanceService userBalanceService;

    @Autowired
    public UserBalanceController(UserBalanceService userBalanceService) {
        this.userBalanceService = userBalanceService;
    }

    //This endpoint method is not needed in the real world application
    //This is just for testing purposes
    @PostMapping("/init")
    public void initUserBalance(){
        userBalanceService.initUserBalance();
    }
}
