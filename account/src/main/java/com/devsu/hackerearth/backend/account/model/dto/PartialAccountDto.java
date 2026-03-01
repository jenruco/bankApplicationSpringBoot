package com.devsu.hackerearth.backend.account.model.dto;

import javax.validation.constraints.NotNull;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class PartialAccountDto {

	@NotNull(message = "El estado de la cuenta es obligatorio")
	private Boolean active;
}
