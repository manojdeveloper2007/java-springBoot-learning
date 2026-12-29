package com.manoj.hellospring.service;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Service;

@Service
@ConditionalOnProperty(
        name = "sql.enable",
        havingValue = "create",
        matchIfMissing = false
)
public class SqlConnection {
    public SqlConnection() {
        System.out.println("Sql Connection Established");
    }
}
