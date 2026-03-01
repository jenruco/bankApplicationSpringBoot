package com.devsu.hackerearth.backend.client.model.dto;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Positive;
import javax.validation.constraints.Size;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class ClientDto {

	private Long id;

	@NotBlank(message = "El dni es obligatorio")
	@Size(max = 15, message = "El dni no puede exceder los 15 caracteres")
	private String dni;

	@NotBlank(message = "El nombre del cliente es obligatorio")
	@Size(max = 200, message = "El nombre no puede exceder los 200 caracteres")
	private String name;

	@NotBlank(message = "La contraseña del cliente es obligatoria")
	@Size(min = 6, max = 200, message = "La contraseña debe tener entre 6 y 200 caracteres")
	private String password;

	@NotBlank(message = "El género del cliente es obligatorio")
	@Size(max = 20, message = "El género no puede exceder los 20 caracteres")
	private String gender;

	@NotNull(message = "La edad del cliente es obligatoria")
	@Positive(message = "La edad debe ser mayor a 0")
	private int age;

	@NotBlank(message = "La dirección del cliente es obligatoria")
	@Size(max = 500, message = "La dirección no puede exceder los 500 caracteres")
	private String address;

	@NotBlank(message = "El teléfono del cliente es obligatoria")
	@Size(max = 15, message = "El teléfono no puede exceder los 15 caracteres")
	private String phone;

	@NotNull(message = "El estado del cliente es obligatorio")
	private Boolean active;
}
