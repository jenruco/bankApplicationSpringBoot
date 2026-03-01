package com.devsu.hackerearth.backend.account.model.dto;

import lombok.AllArgsConstructor;
import lombok.Setter;

import lombok.Getter;

@Getter
@Setter
@AllArgsConstructor
public class AccountCreatedRequest {
    private Long accountId;
    private Long clientId;
}
