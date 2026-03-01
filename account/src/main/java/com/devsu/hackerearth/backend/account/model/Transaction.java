package com.devsu.hackerearth.backend.account.model;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;

import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Transaction extends Base {

	private Date date;
	private String type;
	private Double amount;
	private Double balance;

	@Column(name = "account_id")
	private Long accountId;
}
