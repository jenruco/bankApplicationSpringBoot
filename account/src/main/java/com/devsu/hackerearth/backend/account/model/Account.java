package com.devsu.hackerearth.backend.account.model;

import javax.persistence.Column;
import javax.persistence.Entity;

import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Account extends Base {
    private String number;
    private String type;
    private Double initialAmount;
    private Boolean active;

    @Column(name = "client_id")
    private Long clientId;
}
