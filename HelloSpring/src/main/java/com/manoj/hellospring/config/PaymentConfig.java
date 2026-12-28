package com.manoj.hellospring.config;

import com.manoj.hellospring.service.CreditCardPaymentService;
import com.manoj.hellospring.service.OnlinePaymentService;
import com.manoj.hellospring.service.UserService;
import org.springframework.context.annotation.*;

//we can also create bean using this method
@Configuration
public class PaymentConfig {

    private final UserService service;

    PaymentConfig(UserService service) {
        this.service = service;
    }

    @Bean
    @Scope("prototype")
    public OnlinePaymentService onlinePaymentService() {
        return new OnlinePaymentService(service);
    }

    @Bean
    @Scope(value = "request",proxyMode = ScopedProxyMode.TARGET_CLASS)   // when request comes,then only create bean inside ioc and every new request it creates new bean
    public CreditCardPaymentService creditCardPaymentService() {
        return new CreditCardPaymentService();
    }
}
