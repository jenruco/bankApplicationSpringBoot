package com.devsu.hackerearth.backend.account.controller;

import java.util.Date;
import java.util.List;

import javax.validation.Valid;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.devsu.hackerearth.backend.account.exception.ResourceNotFoundException;
import com.devsu.hackerearth.backend.account.model.dto.BankStatementDto;
import com.devsu.hackerearth.backend.account.model.dto.TransactionDto;
import com.devsu.hackerearth.backend.account.service.TransactionService;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {
    
    private final TransactionService transactionService;

	public TransactionController(TransactionService transactionService) {
		this.transactionService = transactionService;
	}

	/**
	 * Método que retorna la lista de todas las transacciones
	 * 
	 * @return {@link ResponseEntity} con {@link List} de {@link TransactionDto} transacciones
	 * @author Henry Pérez
	 * @version 1.0
	 * @since 01-03-2026
	 * 
	 */
	@GetMapping
    public ResponseEntity<List<TransactionDto>> getAll(){
		// api/transactions
		// Get all transactions
		List<TransactionDto> lista = transactionService.getAll();
		if (lista.isEmpty()) {
			throw new ResourceNotFoundException("No se encontró transacciones al consultar");
		}
		return ResponseEntity.ok(lista);
	}

	/**
	 * Método que retorna la información de una transacción
	 * 
	 * @param id {@link Long} de la transacción
	 * @return {@link ResponseEntity} con {@link TransactionDto} información de la
	 *         transacción
	 * @author Henry Pérez
	 * @version 1.0
	 * @since 01-03-2026
	 * 
	 */
	@GetMapping("/{id}")
    public ResponseEntity<TransactionDto> get(@PathVariable Long id){
		// api/transactions/{id}
		// Get transactions by id
		TransactionDto account = transactionService.getById(id);
		if(account == null) {
			throw new ResourceNotFoundException("Transacción no encontrada");
		}
		return ResponseEntity.ok(account);
	}

	/**
	 * Método que crea una nueva transacción
	 * 
	 * @param accountDto {@link AccountDto} con datos para la nueva transacción
	 * @return {@link ResponseEntity} con {@link AccountDto} información de la transacción
	 * @author Henry Pérez
	 * @version 1.0
	 * @since 01-03-2026
	 * 
	 */
	@PostMapping
	public ResponseEntity<TransactionDto> create(@RequestBody @Valid TransactionDto transactionDto){
		// api/transactions
		// Create transactions
		TransactionDto transaction = transactionService.create(transactionDto);
		if(transaction == null) {
			throw new ResourceNotFoundException("No se obtuvo la transacción guardada");
		}
		return ResponseEntity.ok(transaction);
	}

	/**
	 * Método que genera reporte de movimiento en las cuentas
	 * 
	 * @param clientId {@link Long} Id del cliente
	 * @param dateTransactionStart {@link Date} Fecha desde
	 * @param dateTransactionEnd {@link Date} Fecha hasta
	 * @return {@link ResponseEntity} con {@link List} de {@link BankStatementDto} información de las cuentas
	 * 
	 * @author Henry Pérez
	 * @version 1.0
	 * @since 01-03-2026
	 * 
	 */
	@GetMapping("/clients/{clientId}/report")
    public ResponseEntity<List<BankStatementDto>> report(@PathVariable Long clientId, @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") Date dateTransactionStart, @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") Date dateTransactionEnd) {
		// api/transactions/clients/{clientId}/report
        // Get report
		List<BankStatementDto> report = transactionService.getAllByAccountClientIdAndDateBetween(clientId, dateTransactionStart, dateTransactionEnd);
		if(report.isEmpty()) {
			throw new ResourceNotFoundException("No se obtuvo el reporte");
		}
        return ResponseEntity.ok(report);
	}
}
