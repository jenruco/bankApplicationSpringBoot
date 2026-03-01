package com.devsu.hackerearth.backend.account.config;

import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.devsu.hackerearth.backend.account.model.dto.AccountCreatedRequest;
import com.devsu.hackerearth.backend.account.model.dto.AccountValidatedResponse;
@Configuration
public class QueueConfig {

    @Bean
    public Queue<AccountCreatedRequest> accountCreatedRequest() {
        return new ConcurrentLinkedQueue<>();
    }

    @Bean
    public Queue<AccountValidatedResponse> accountValidatedResponse() {
        return new ConcurrentLinkedQueue<>();
    }
}
