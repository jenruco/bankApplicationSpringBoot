package com.devsu.hackerearth.backend.account.model.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class AccountValidatedResponse {
    private Long accountId;
    private Long clientId;
    private Boolean valid;
}
