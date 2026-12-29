package com.manoj.hellospring.service;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Service;

@Service
@ConditionalOnProperty(
        name = "nosql.enable",
        havingValue = "create",
        matchIfMissing = false
)
public class NoSqlConnection {
    public NoSqlConnection() {
        System.out.println("NoSql connection established");
    }
}
