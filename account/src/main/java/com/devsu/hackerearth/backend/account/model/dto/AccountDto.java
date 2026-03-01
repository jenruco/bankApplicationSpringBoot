package com.devsu.hackerearth.backend.account.model.dto;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Positive;
import javax.validation.constraints.PositiveOrZero;
import javax.validation.constraints.Size;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class AccountDto {

	private Long id;

	@NotBlank(message = "El número de la cuenta es obligatorio")
	@Size(max = 20, message = "El número de la cuenta no puede exceder los 20 caracteres")
	private String number;

	@NotBlank(message = "El tipo de la cuenta es obligatorio")
	@Size(max = 50, message = "El tipo de la cuenta no puede exceder los 50 caracteres")
	private String type;

	@NotNull(message = "El monto inicial de la cuenta es obligatorio")
	@PositiveOrZero(message = "El monto inicial no puede ser negativo")
	private Double initialAmount;

	private Boolean active;

	@NotNull(message = "El id del cliente es obligatorio")
	@Positive(message = "El id del cliente debe ser mayor a 0")
	private Long clientId;
}
