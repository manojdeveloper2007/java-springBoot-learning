package com.manoj.hellospring.controller;
import com.manoj.hellospring.service.Payment;
import com.manoj.hellospring.service.UserService;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

// by default every bean is a singleton scope,it is eager initialization
@RestController
public class UserController {
    private final UserService service;
    private final Payment payment;
    private final Payment creditCard;

    public UserController(UserService service,
                          @Qualifier("onlinePaymentService") Payment payment,
                          @Qualifier("creditCardPaymentService") Payment creditCard) {
        System.out.println("UserController initiated in Ioc");
        System.out.println("Inside Controller : "+service.hashCode());
        this.payment = payment;
        this.service = service;
        this.creditCard = creditCard;
    }

    @PostConstruct
    public void afterInit() {
        System.out.println("After Creation of UserController");
    }

    @PreDestroy
    public void beforeDestroy() {
        System.out.println("UserController are almost go to die !");
    }

    @GetMapping("/credit")
    public ResponseEntity<String> getUsers() {
        creditCard.pay();
        return ResponseEntity.ok("Amount credited successfully");
    }
}
