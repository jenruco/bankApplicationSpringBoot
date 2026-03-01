package com.devsu.hackerearth.backend.account.exception;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class ExceptionResponse {
    private Integer code;
    private String message;
    private LocalDateTime date;
}