package com.devsu.hackerearth.backend.account.service;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.devsu.hackerearth.backend.account.exception.ResourceNotFoundException;
import com.devsu.hackerearth.backend.account.model.Account;
import com.devsu.hackerearth.backend.account.model.Transaction;
import com.devsu.hackerearth.backend.account.model.dto.BankStatementDto;
import com.devsu.hackerearth.backend.account.model.dto.TransactionDto;
import com.devsu.hackerearth.backend.account.model.mapper.TransactionMapper;
import com.devsu.hackerearth.backend.account.repository.AccountRepository;
import com.devsu.hackerearth.backend.account.repository.ClientIdAndDateRangeProjection;
import com.devsu.hackerearth.backend.account.repository.TransactionRepository;

@Service
public class TransactionServiceImpl implements TransactionService {

    private final TransactionRepository transactionRepository;
    private final TransactionMapper transactionMapper;
    private final AccountRepository accountRepository;

    public TransactionServiceImpl(TransactionRepository transactionRepository,
            TransactionMapper transactionMapper,
            AccountRepository accountRepository) {
        this.transactionRepository = transactionRepository;
        this.transactionMapper = transactionMapper;
        this.accountRepository = accountRepository;
    }

    /**
	 * Método que retorna la lista de todas las transacciones
	 * 
	 * @return {@link List} de {@link TransactionDto} transacciones
	 * @author Henry Pérez
	 * @version 1.0
	 * @since 01-03-2026
	 * 
	 */
    @Override
    public List<TransactionDto> getAll() {
        // Get all transactions
        List<Transaction> transactions = transactionRepository.findAll();
        if (transactions.isEmpty()) {
            throw new ResourceNotFoundException("No se encontró transacciones");
        }
        return transactionMapper.toDtoList(transactions);
    }

    /**
	 * Método que retorna la información de una transacción
	 * 
	 * @param id {@link Long} de la transacción
	 * @return {@link TransactionDto} información de la transacción
	 * @author Henry Pérez
	 * @version 1.0
	 * @since 01-03-2026
	 * 
	 */
    @Override
    public TransactionDto getById(Long id) {
        // Get transactions by id
        if (id == null) {
            throw new ResourceNotFoundException("El identificador es obligatorio para buscar la transacción");
        }
        Transaction transaction = transactionRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("No se encontró la transacción buscada"));
        return transactionMapper.toDto(transaction);
    }

    /**
	 * Método que crea una nueva transacción
	 * 
	 * @param transactionDto {@link TransactionDto} con datos para la nueva transacción
	 * @return {@link TransactionDto} información de la transacción
	 * @author Henry Pérez
	 * @version 1.0
	 * @since 01-03-2026
	 * 
	 */
    @Override
    @Transactional
    public TransactionDto create(TransactionDto transactionDto) {
        // Create transaction
        if (transactionDto.getAccountId() == null) {
            throw new ResourceNotFoundException("El identificador de la cuenta es obligatorio");
        }

        // A fin de dar cumplimiento al F2.1 se aplica lógica para que en
        // DEPOSITO siempre el monto sea + y en
        // RETIRO siempre el monto sea -

        if ("DEPOSITO".equalsIgnoreCase(transactionDto.getType())
                && transactionDto.getAmount() < 0) {
            throw new IllegalArgumentException("Para depósito unicamente se admite montos positivos");
        } else if ("RETIRO".equalsIgnoreCase(transactionDto.getType())
                && transactionDto.getAmount() > 0) {
            throw new IllegalArgumentException("Para retiro unicamente se admite montos negativos");
        }

        Account account = accountRepository.findById(transactionDto.getAccountId()).orElseThrow(
                () -> new ResourceNotFoundException("No se encontró la cuenta"));

        Double currentBalance = account.getInitialAmount();

        // Aplicar principio de Event-Sourcing para obtener saldo de la cuenta
        List<Transaction> transactionsList = transactionRepository.findByAccountId(account.getId());
        for (Transaction transac : transactionsList) {
            currentBalance += transac.getAmount();
        }

        if ("DEPOSITO".equalsIgnoreCase(transactionDto.getType())) {
            currentBalance += transactionDto.getAmount();
        } else if ("RETIRO".equalsIgnoreCase(transactionDto.getType())) {
            if ((currentBalance + transactionDto.getAmount()) < 0) {
                throw new IllegalArgumentException("Saldo no disponible");
            }
            currentBalance += transactionDto.getAmount();
        }

        Transaction newTransaction = new Transaction();
        newTransaction.setDate(new Date());
        newTransaction.setType(transactionDto.getType());
        newTransaction.setAmount(transactionDto.getAmount());
        newTransaction.setAccountId(transactionDto.getAccountId());
        newTransaction.setBalance(currentBalance);

        Transaction saveTransaction = transactionRepository.save(newTransaction);

        return transactionMapper.toDto(saveTransaction);
    }

    /**
	 * Método que genera reporte de movimiento en las cuentas
	 * 
	 * @param clientId {@link Long} Id del cliente
	 * @param dateTransactionStart {@link Date} Fecha desde
	 * @param dateTransactionEnd {@link Date} Fecha hasta
	 * @return {@link List} de {@link BankStatementDto} información de las cuentas
	 * 
	 * @author Henry Pérez
	 * @version 1.0
	 * @since 01-03-2026
	 * 
	 */
    @Override
    public List<BankStatementDto> getAllByAccountClientIdAndDateBetween(Long clientId, Date dateTransactionStart,
            Date dateTransactionEnd) {
        // Report
        List<ClientIdAndDateRangeProjection> transactions = transactionRepository.findByClientIdAndDateRange(clientId,
                dateTransactionStart, dateTransactionEnd);

        List<BankStatementDto> listStatement = transactions.stream()
                .map(e -> new BankStatementDto(
                        e.getDate(),
                        clientId.toString(),
                        e.getAccountNumber(),
                        e.getAccountType(),
                        e.getInitialAmount(),
                        e.getActive(),
                        e.getTransactionType(),
                        e.getTransactionAmount(),
                        e.getTransactionBalance()))
                .collect(Collectors.toList());

        return listStatement;
    }

    @Override
    public TransactionDto getLastByAccountId(Long accountId) {
        // If you need it
        return null;
    }

}
