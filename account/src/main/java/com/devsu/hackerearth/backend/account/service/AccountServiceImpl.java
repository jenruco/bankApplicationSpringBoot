package com.devsu.hackerearth.backend.account.service;

import java.util.List;
import java.util.Queue;

import org.slf4j.LoggerFactory;
import org.slf4j.Logger;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.devsu.hackerearth.backend.account.exception.ResourceNotFoundException;
import com.devsu.hackerearth.backend.account.model.Account;
import com.devsu.hackerearth.backend.account.model.dto.AccountCreatedRequest;
import com.devsu.hackerearth.backend.account.model.dto.AccountDto;
import com.devsu.hackerearth.backend.account.model.dto.AccountValidatedResponse;
import com.devsu.hackerearth.backend.account.model.dto.PartialAccountDto;
import com.devsu.hackerearth.backend.account.model.mapper.AccountMapper;
import com.devsu.hackerearth.backend.account.repository.AccountRepository;

@Service
public class AccountServiceImpl implements AccountService {

    private final static Logger log = LoggerFactory.getLogger(AccountServiceImpl.class);
    private final AccountRepository accountRepository;
    private final AccountMapper accountMapper;
    private final Queue<AccountCreatedRequest> requestQueue;
    private final Queue<AccountValidatedResponse> responseQueue;

    public AccountServiceImpl(AccountRepository accountRepository,
            AccountMapper accountMapper,
            Queue<AccountCreatedRequest> requestQueue,
            Queue<AccountValidatedResponse> responseQueue) {
        this.accountRepository = accountRepository;
        this.accountMapper = accountMapper;
        this.requestQueue = requestQueue;
        this.responseQueue = responseQueue;
    }

    /**
     * Método que retorna la lista de todas las cuentas
     * 
     * @return {@link List} de {@link AccountDto} cuentas
     * @author Henry Pérez
     * @version 1.0
     * @since 01-03-2026
     * 
     */
    @Override
    public List<AccountDto> getAll() {
        // Get all accounts
        List<Account> cuentas = accountRepository.findAll();
        if (cuentas.isEmpty()) {
            throw new ResourceNotFoundException("No se encontró cuentas");
        }
        return accountMapper.toDtoList(cuentas);
    }

    /**
     * Método que retorna la información de una cuenta
     * 
     * @param id {@link Long} de la cuenta
     * @return {@link AccountDto} información de la cuenta
     * @author Henry Pérez
     * @version 1.0
     * @since 01-03-2026
     * 
     */
    @Override
    public AccountDto getById(Long id) {
        // Get accounts by id
        if (id == null) {
            throw new ResourceNotFoundException("El identificador es obligatorio para buscar la cuenta");
        }
        Account account = accountRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("No se encontró la cuenta buscada"));
        return accountMapper.toDto(account);
    }

    /**
     * Método que crea una nueva cuenta
     * 
     * @param accountDto {@link AccountDto} con datos para la nueva cuenta
     * @return {@link AccountDto} información de la cuenta
     * @author Henry Pérez
     * @version 1.0
     * @since 01-03-2026
     * 
     */
    @Override
    @Transactional
    public AccountDto create(AccountDto accountDto) {
        // Create account
        Account newAccount = new Account();
        newAccount.setNumber(accountDto.getNumber());
        newAccount.setType(accountDto.getType());
        newAccount.setInitialAmount(accountDto.getInitialAmount());

        // Se crea en estado inactivo hasta que se valide que el cliente existe
        // mediante comunicación asíncrona
        newAccount.setActive(false);
        newAccount.setClientId(accountDto.getClientId());

        Account saveAccount = accountRepository.save(newAccount);

        AccountCreatedRequest createdReq = new AccountCreatedRequest(saveAccount.getId(), saveAccount.getClientId());
        requestQueue.add(createdReq);

        return accountMapper.toDto(saveAccount);
    }

    /**
     * Método que edita una cuenta
     * 
     * @param id         {@link Long} de la cuenta a editar
     * @param accountDto {@link AccountDto} con datos para la cuenta
     * @return {@link AccountDto} información de la cuenta
     * @author Henry Pérez
     * @version 1.0
     * @since 01-03-2026
     * 
     */
    @Override
    @Transactional
    public AccountDto update(Long id, AccountDto accountDto) {
        // Update account
        if (id == null) {
            throw new ResourceNotFoundException("El identificador es obligatorio para actualizar la cuenta");
        }
        if (accountDto.getActive() == null) {
            throw new ResourceNotFoundException("El estado es obligatorio para actualizar la cuenta");
        }
        Account accountDb = accountRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("No se encontró la cuenta buscada para actualización"));

        accountDb.setNumber(accountDto.getNumber());
        accountDb.setType(accountDto.getType());
        accountDb.setInitialAmount(accountDto.getInitialAmount());
        accountDb.setActive(accountDto.getActive());
        accountDb.setClientId(accountDto.getClientId());

        Account updatedAccount = accountRepository.save(accountDb);

        return accountMapper.toDto(updatedAccount);
    }

    /**
     * Método que edita parcialmente una cuenta
     * 
     * @param id                {@link Long} de la cuenta a editar
     * @param partialAccountDto {@link PartialAccountDto} con datos para la cuenta
     * @return {@link AccountDto} información de la cuenta
     * @author Henry Pérez
     * @version 1.0
     * @since 01-03-2026
     * 
     */
    @Override
    @Transactional
    public AccountDto partialUpdate(Long id, PartialAccountDto partialAccountDto) {
        // Partial update account
        if (id == null) {
            throw new ResourceNotFoundException(
                    "El identificador es obligatorio para actualización parcial de la cuenta");
        }
        Account accountDb = accountRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("No se encontró la cuenta buscada para actualización parcial"));

        accountDb.setActive(partialAccountDto.getActive());

        Account updatedAccount = accountRepository.save(accountDb);

        return accountMapper.toDto(updatedAccount);
    }

    /**
     * Método que elimina (soft-delete) una cuenta
     * 
     * @param id {@link Long} de la cuenta a eliminar
     * @return {@link void} no retorna ningún valor
     * 
     * @author Henry Pérez
     * @version 1.0
     * @since 01-03-2026
     * 
     */
    @Override
    @Transactional
    public void deleteById(Long id) {
        // Delete account
        // Se realiza soft-delete
        if (id == null) {
            throw new ResourceNotFoundException("El identificador es obligatorio para eliminación de la cuenta");
        }
        Account accountDb = accountRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("No se encontró la cuenta buscada para eliminación"));

        accountDb.setActive(false);

        accountRepository.save(accountDb);
    }

    /**
     * Método simulación kafka que escucha cuando se lanza evento desde ms-cliente
     * indicando si el cliente existe, aquí si el cliente existe se activará la cuenta
     * 
     * @author Henry Pérez
     * @version 1.0
     * @since 01-03-2026
     * 
     */
    @Scheduled(fixedDelay = 2000) // Simulación porque esto lo manejaría kafka
    public void processValidationResponses() {
        while (!responseQueue.isEmpty()) {
            AccountValidatedResponse response = responseQueue.poll();
            if (response != null) {
                Account account = accountRepository.findById(response.getAccountId()).orElse(null);
                if (account == null) {
                    log.error("Error al validar cuenta, la cuenta no se encontró con el id: {}",
                            response.getAccountId());
                } else {
                    if (response.getValid()) {
                        account.setActive(true);
                        log.info("La cuenta con id {} se activó correctamente", response.getAccountId());
                    } else {
                        account.setActive(false);
                        log.info("La cuenta con id {} no se activó, validar", response.getAccountId());
                    }
                    accountRepository.save(account);
                }
            } else {
                log.error("No hay cuentas validadas en cola");
            }
        }
    }
}
