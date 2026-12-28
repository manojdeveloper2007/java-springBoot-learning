package com.manoj.hellospring.service;

import jakarta.annotation.PostConstruct;

public class OnlinePaymentService implements Payment {

    private final UserService userService;

    public OnlinePaymentService(UserService userSevice) {
        this.userService = userSevice;
        System.out.println("OnlinePayment is initiate");
        System.out.println("Inside Payment : "+userSevice.hashCode());
    }

    @PostConstruct
    @Override
    public void processingPayment() {
        System.out.println("Processing online payment amount...");
    }

    @Override
    public void pay() {

    }
}
