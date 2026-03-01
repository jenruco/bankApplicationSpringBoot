package com.devsu.hackerearth.backend.account.model.dto;

import java.util.Date;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Positive;
import javax.validation.constraints.Size;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class TransactionDto {

	private Long id;
	private Date date;

	@NotBlank(message = "El tipo de transacción es obligatorio")
	@Size(max = 50, message = "El tipo de transacción no puede exceder los 50 caracteres")
	@Pattern(regexp = "DEPOSITO|RETIRO", message = "El tipo unicamente puede ser DEPOSITO o RETIRO")

	private String type;

	@NotNull(message = "El monto de la cuenta es obligatorio")
	private Double amount;

	private Double balance;

	@NotNull(message = "El id de la cuenta es obligatorio")
	@Positive(message = "El id de la cuenta debe ser mayor a 0")
	private Long accountId;
}
