package com.devsu.hackerearth.backend.account.controller;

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

import com.devsu.hackerearth.backend.account.exception.ResourceNotFoundException;
import com.devsu.hackerearth.backend.account.model.dto.AccountDto;
import com.devsu.hackerearth.backend.account.model.dto.PartialAccountDto;
import com.devsu.hackerearth.backend.account.service.AccountService;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

	private final AccountService accountService;

	public AccountController(AccountService accountService) {
		this.accountService = accountService;
	}

	/**
	 * Método que retorna la lista de todas las cuentas
	 * 
	 * @return {@link ResponseEntity} con {@link List} de {@link AccountDto} cuentas
	 * @author Henry Pérez
	 * @version 1.0
	 * @since 01-03-2026
	 * 
	 */
	@GetMapping
	public ResponseEntity<List<AccountDto>> getAll() {
		// api/accounts
		// Get all accounts
		List<AccountDto> lista = accountService.getAll();
		if (lista.isEmpty()) {
			throw new ResourceNotFoundException("No se encontró cuentas al consultar");
		}
		return ResponseEntity.ok(lista);
	}

	/**
	 * Método que retorna la información de una cuenta
	 * 
	 * @param id {@link Long} de la cuenta
	 * @return {@link ResponseEntity} con {@link AccountDto} información de la
	 *         cuenta
	 * @author Henry Pérez
	 * @version 1.0
	 * @since 01-03-2026
	 * 
	 */
	@GetMapping("/{id}")
	public ResponseEntity<AccountDto> get(@PathVariable Long id) {
		// api/accounts/{id}
		// Get accounts by id
		AccountDto account = accountService.getById(id);
		if (account == null) {
			throw new ResourceNotFoundException("Cuenta no encontrada");
		}
		return ResponseEntity.ok(account);
	}

	/**
	 * Método que crea una nueva cuenta
	 * 
	 * @param accountDto {@link AccountDto} con datos para la nueva cuenta
	 * @return {@link ResponseEntity} con {@link AccountDto} información de la
	 *         cuenta
	 * @author Henry Pérez
	 * @version 1.0
	 * @since 01-03-2026
	 * 
	 */
	@PostMapping
	public ResponseEntity<AccountDto> create(@Valid @RequestBody AccountDto accountDto) {
		// api/accounts
		// Create accounts
		AccountDto saveAccount = accountService.create(accountDto);
		if (saveAccount == null) {
			throw new ResourceNotFoundException("No se obtuvo la cuenta al consultar");
		}
		return ResponseEntity.status(HttpStatus.CREATED).body(saveAccount);
	}

	/**
	 * Método que edita una cuenta
	 * 
	 * @param id {@link Long} de la cuenta a editar
	 * @param accountDto {@link AccountDto} con datos para la cuenta
	 * @return {@link ResponseEntity} con {@link AccountDto} información de la
	 *         cuenta
	 * @author Henry Pérez
	 * @version 1.0
	 * @since 01-03-2026
	 * 
	 */
	@PutMapping("/{id}")
	public ResponseEntity<AccountDto> update(@PathVariable Long id, @Valid @RequestBody AccountDto accountDto) {
		// api/accounts/{id}
		// Update accounts
		AccountDto updatedAccount = accountService.update(id, accountDto);
		if (updatedAccount == null) {
			throw new ResourceNotFoundException("No se obtuvo la cuenta actualizada");
		}
		return ResponseEntity.ok(updatedAccount);
	}

	/**
	 * Método que edita parcialmente una cuenta
	 * 
	 * @param id {@link Long} de la cuenta a editar
	 * @param partialAccountDto {@link PartialAccountDto} con datos para la cuenta
	 * @return {@link ResponseEntity} con {@link AccountDto} información de la
	 *         cuenta
	 * @author Henry Pérez
	 * @version 1.0
	 * @since 01-03-2026
	 * 
	 */
	@PatchMapping("/{id}")
	public ResponseEntity<AccountDto> partialUpdate(@PathVariable Long id,
			@Valid @RequestBody PartialAccountDto partialAccountDto) {
		// api/accounts/{id}
		// Partial update accounts
		AccountDto updatedAccunt = accountService.partialUpdate(id, partialAccountDto);
		if (updatedAccunt == null) {
			throw new ResourceNotFoundException("No se obtuvo la cuenta actualizada");
		}
		return ResponseEntity.ok(updatedAccunt);
	}

	/**
	 * Método que elimina (soft-delete) una cuenta
	 * 
	 * @param id {@link Long} de la cuenta a eliminar
	 * @return {@link ResponseEntity} con {@link void} no retorna ningún valor
	 * 
	 * @author Henry Pérez
	 * @version 1.0
	 * @since 01-03-2026
	 * 
	 */
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable Long id) {
		// api/accounts/{id}
		// Delete accounts
		accountService.deleteById(id);
		return ResponseEntity.noContent().build();
	}
}
