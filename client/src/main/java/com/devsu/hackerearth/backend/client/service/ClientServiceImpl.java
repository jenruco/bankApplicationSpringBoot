package com.devsu.hackerearth.backend.client.service;

import java.util.List;
import java.util.Queue;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.devsu.hackerearth.backend.client.exception.ResourceNotFoundException;
import com.devsu.hackerearth.backend.client.model.Client;
import com.devsu.hackerearth.backend.client.model.dto.AccountCreatedRequest;
import com.devsu.hackerearth.backend.client.model.dto.AccountValidatedResponse;
import com.devsu.hackerearth.backend.client.model.dto.ClientDto;
import com.devsu.hackerearth.backend.client.model.dto.PartialClientDto;
import com.devsu.hackerearth.backend.client.model.mapper.ClientMapper;
import com.devsu.hackerearth.backend.client.repository.ClientRepository;

@Service
public class ClientServiceImpl implements ClientService {

	private final static Logger log = LoggerFactory.getLogger(ClientServiceImpl.class);
	private final ClientRepository clientRepository;
	private final ClientMapper clientMapper;
	private final Queue<AccountCreatedRequest> requestQueue;
	private final Queue<AccountValidatedResponse> responseQueue;

	public ClientServiceImpl(ClientRepository clientRepository,
			ClientMapper clientMapper,
			Queue<AccountCreatedRequest> requestQueue,
			Queue<AccountValidatedResponse> responseQueue
		) {
		this.clientRepository = clientRepository;
		this.clientMapper = clientMapper;
		this.requestQueue = requestQueue;
		this.responseQueue = responseQueue;
	}

	/**
	 * Método que retorna la lista de todos los clientes
	 * 
	 * @return {@link List} de {@link ClientDto} clientes
	 * @author Henry Pérez
	 * @version 1.0
	 * @since 01-03-2026
	 * 
	 */
	@Override
	public List<ClientDto> getAll() {
		// Get all clients
		List<Client> clientes = clientRepository.findAll();
		if (clientes.isEmpty()) {
			throw new ResourceNotFoundException("No se encontró clientes");
		}
		return clientMapper.toDtoList(clientes);
	}

	/**
	 * Método que retorna la información de un cliente
	 * 
	 * @param id {@link Long} del cliente
	 * @return {@link ClientDto} información del cliente
	 * @author Henry Pérez
	 * @version 1.0
	 * @since 01-03-2026
	 * 
	 */
	@Override
	public ClientDto getById(Long id) {
		// Get clients by id
		if (id == null) {
			throw new ResourceNotFoundException("El identificador es obligatorio para buscar el cliente");
		}
		Client client = clientRepository.findById(id).orElseThrow(
				() -> new ResourceNotFoundException("No se encontró el usuario buscado"));
		return clientMapper.toDto(client);
	}

	/**
	 * Método que crea un nuevo cliente
	 * 
	 * @param clientDto {@link ClientDto} con datos para el nuevo cliente
	 * @return {@link ClientDto} información del cliente
	 * @author Henry Pérez
	 * @version 1.0
	 * @since 01-03-2026
	 * 
	 */
	@Override
	@Transactional
	public ClientDto create(ClientDto clientDto) {
		Client newClient = new Client();
		newClient.setDni(clientDto.getDni());
		newClient.setName(clientDto.getName());
		newClient.setPassword(clientDto.getPassword());
		newClient.setGender(clientDto.getGender());
		newClient.setAge(clientDto.getAge());
		newClient.setAddress(clientDto.getAddress());
		newClient.setPhone(clientDto.getPhone());
		newClient.setActive(clientDto.getActive());

		Client saveClient = clientRepository.save(newClient);

		return clientMapper.toDto(saveClient);
	}

	/**
	 * Método que edita un cliente
	 * 
	 * @param id {@link Long} del cliente a editar
	 * @param clientDto {@link ClientDto} con datos para el cliente
	 * @return {@link ClientDto} información del cliente
	 * @author Henry Pérez
	 * @version 1.0
	 * @since 01-03-2026
	 * 
	 */
	@Override
	@Transactional
	public ClientDto update(Long id, ClientDto clientDto) {
		// Update client
		if (id == null) {
			throw new ResourceNotFoundException("El identificador es obligatorio para actualizar el cliente");
		}
		Client clientDb = clientRepository.findById(id).orElseThrow(
				() -> new ResourceNotFoundException("No se encontró el usuario buscado para actualización"));

		clientDb.setDni(clientDto.getDni());
		clientDb.setName(clientDto.getName());
		clientDb.setPassword(clientDto.getPassword());
		clientDb.setGender(clientDto.getGender());
		clientDb.setAge(clientDto.getAge());
		clientDb.setAddress(clientDto.getAddress());
		clientDb.setPhone(clientDto.getPhone());
		clientDb.setActive(clientDto.getActive());

		Client updatedClient = clientRepository.save(clientDb);

		return clientMapper.toDto(updatedClient);
	}

	/**
	 * Método que edita parcialmente un cliente
	 * 
	 * @param id {@link Long} del cliente a editar
	 * @param partialClientDto {@link PartialClientDto} con datos para el cliente
	 * @return {@link ClientDto} información del cliente
	 * @author Henry Pérez
	 * @version 1.0
	 * @since 01-03-2026
	 * 
	 */
	@Override
	@Transactional
	public ClientDto partialUpdate(Long id, PartialClientDto partialClientDto) {
		// Partial update account
		if (id == null) {
			throw new ResourceNotFoundException(
					"El identificador es obligatorio para actualización parcial del cliente");
		}
		Client clientDb = clientRepository.findById(id).orElseThrow(
				() -> new ResourceNotFoundException("No se encontró el usuario buscado para actualización parcial"));
		
		clientDb.setActive(partialClientDto.getActive());

		Client updatedClient = clientRepository.save(clientDb);

		return clientMapper.toDto(updatedClient);
	}

	/**
	 * Método que elimina (soft-delete) un cliente
	 * 
	 * @param id {@link Long} del cliente a eliminar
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
		// Delete client
		// Se realiza soft-delete
		if (id == null) {
			throw new ResourceNotFoundException("El identificador es obligatorio para eliminación del cliente");
		}
		Client clientDb = clientRepository.findById(id).orElseThrow(
				() -> new ResourceNotFoundException("No se encontró el usuario buscado para eliminación"));

		clientDb.setActive(false);

		clientRepository.save(clientDb);
	}

	/**
	 * Método de simulación que será ejecutado cuando ms-account lance el evento para validar la existencia del cliente, 
	 * aquí se valida si el cliente existe y se lanza nuevamente evento para que en mc-account se active la cuenta en caso
	 * de que el cliente si exista
	 * 
	 * @author Henry Pérez
	 * @version 1.0
	 * @since 01-03-2026
	 * 
	 */
	@Scheduled(fixedDelay = 2000)
	public void processAccountValidationRequest() {
		while(!requestQueue.isEmpty()) {
			AccountCreatedRequest request = requestQueue.poll();
			if(request != null) {
				Client client = clientRepository.findById(request.getClientId()).orElse(null);
				AccountValidatedResponse response = new AccountValidatedResponse();
				response.setAccountId(request.getAccountId());
				response.setClientId(request.getClientId());
				if(client == null) {
					response.setValid(false);
				} else {
					response.setValid(true);
				}
				responseQueue.add(response);
			} else {
				log.error("No hay cuentas para validar en cola");
			}
		}
	}
}
