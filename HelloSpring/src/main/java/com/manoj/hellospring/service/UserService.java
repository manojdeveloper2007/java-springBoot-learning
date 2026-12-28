package com.manoj.hellospring.service;
import com.manoj.hellospring.entity.User;
import lombok.Getter;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

//this create a new component ob ioc container
@Getter
@Service
@Scope("prototype")    // -> prototype scope creates every time new bean and it is lazy initialization
public class UserService {

    public UserService() {
        System.out.println("UserService initiated in Ioc");
    }

    private List<User> users = new ArrayList<>(List.of(
            new User(100L,"Manoj"),
            new User(101L,"Sanjay"),
            new User(102L,"Anvar")

    ));

}
