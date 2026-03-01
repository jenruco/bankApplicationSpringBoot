package com.devsu.hackerearth.backend.client.controller;

import java.util.List;

import javax.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.devsu.hackerearth.backend.client.exception.ResourceNotFoundException;
import com.devsu.hackerearth.backend.client.model.dto.ClientDto;
import com.devsu.hackerearth.backend.client.model.dto.PartialClientDto;
import com.devsu.hackerearth.backend.client.service.ClientService;

@RestController
@RequestMapping("/api/clients")
public class ClientController {

	private final ClientService clientService;

	public ClientController(ClientService clientService) {
		this.clientService = clientService;
	}

	/**
	 * Método que retorna la lista de todos los clientes
	 * 
	 * @return {@link ResponseEntity} con {@link List} de {@link ClientDto} clientes
	 * @author Henry Pérez
	 * @version 1.0
	 * @since 01-03-2026
	 * 
	 */
	@GetMapping
	public ResponseEntity<List<ClientDto>> getAll(){
		// api/clients
		// Get all clients
		List<ClientDto> lista = clientService.getAll();
		if (lista.isEmpty()) {
			throw new ResourceNotFoundException("No se encontró clientes al consultar");
		}
		return ResponseEntity.ok(lista);
	}

	/**
	 * Método que retorna la información de un cliente
	 * 
	 * @param id {@link Long} del cliente
	 * @return {@link ResponseEntity} con {@link ClientDto} información del cliente
	 * @author Henry Pérez
	 * @version 1.0
	 * @since 01-03-2026
	 * 
	 */
	@GetMapping("/{id}")
	public ResponseEntity<ClientDto> get(@PathVariable Long id){
		// api/clients/{id}
		// Get clients by id
		ClientDto client = clientService.getById(id);
		if(client == null) {
			throw new ResourceNotFoundException("Cliente no encontrado");
		}
		return ResponseEntity.ok(client);
	}

	/**
	 * Método que crea un nuevo cliente
	 * 
	 * @param clientDto {@link ClientDto} con datos para el nuevo cliente
	 * @return {@link ResponseEntity} con {@link ClientDto} información del cliente
	 * @author Henry Pérez
	 * @version 1.0
	 * @since 01-03-2026
	 * 
	 */
	@PostMapping
	public ResponseEntity<ClientDto> create(@Valid @RequestBody ClientDto clientDto){
		// api/clients
		// Create client
		ClientDto saveClient = clientService.create(clientDto);
		if(saveClient == null) {
			throw new ResourceNotFoundException("No se obtuvo el cliente al consultar");
		}
		return ResponseEntity.status(HttpStatus.CREATED).body(saveClient);
	}

	/**
	 * Método que edita un cliente
	 * 
	 * @param id {@link Long} del cliente a editar
	 * @param clientDto {@link ClientDto} con datos para el cliente
	 * @return {@link ResponseEntity} con {@link ClientDto} información del cliente
	 * @author Henry Pérez
	 * @version 1.0
	 * @since 01-03-2026
	 * 
	 */
	@PutMapping("/{id}")
	public ResponseEntity<ClientDto> update(@PathVariable Long id, @Valid @RequestBody ClientDto clientDto){
		// api/clients/{id}
		// Update client
		ClientDto updatedClient = clientService.update(id, clientDto);
		if(updatedClient == null) {
			throw new ResourceNotFoundException("No se obtuvo el cliente actualizado");
		}
		return ResponseEntity.ok(updatedClient);
	}

	/**
	 * Método que edita parcialmente un cliente
	 * 
	 * @param id {@link Long} del cliente a editar
	 * @param partialClientDto {@link PartialClientDto} con datos para el cliente
	 * @return {@link ResponseEntity} con {@link ClientDto} información del cliente
	 * @author Henry Pérez
	 * @version 1.0
	 * @since 01-03-2026
	 * 
	 */
	@PatchMapping("/{id}")
	public ResponseEntity<ClientDto> partialUpdate(@PathVariable Long id, @Valid @RequestBody PartialClientDto partialClientDto){
		// api/accounts/{id}
		// Partial update accounts
		ClientDto updatedClient = clientService.partialUpdate(id, partialClientDto);
		if(updatedClient == null) {
			throw new ResourceNotFoundException("No se obtuvo el cliente actualizado");
		}
		return ResponseEntity.ok(updatedClient);
	}

	/**
	 * Método que elimina (soft-delete) un cliente
	 * 
	 * @param id {@link Long} del cliente a eliminar
	 * @return {@link ResponseEntity} con {@link void} no retorna ningún valor
	 * 
	 * @author Henry Pérez
	 * @version 1.0
	 * @since 01-03-2026
	 * 
	 */
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable Long id){
		// api/clients/{id}
		// Delete client
		clientService.deleteById(id);
		return ResponseEntity.noContent().build();
	}
}
