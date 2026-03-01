package com.devsu.hackerearth.backend.client.model;

import javax.persistence.Entity;

import lombok.Setter;
import lombok.Getter;

@Entity
@Getter
@Setter
public class Client extends Person {
	private String password;
	private Boolean active;
}
