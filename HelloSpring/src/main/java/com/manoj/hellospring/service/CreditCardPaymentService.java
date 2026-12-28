package com.manoj.hellospring.service;

import jakarta.annotation.PostConstruct;

public class CreditCardPaymentService implements Payment{

    public CreditCardPaymentService() {
        System.out.println("CreditCard initiate");
    }

    @Override
    public void pay() {
        System.out.println("Amount pay successfully");
    }

    @PostConstruct
    @Override
    public void processingPayment() {
        System.out.println(this.hashCode());
        System.out.println("Processing credit card amount ...");
    }
}
