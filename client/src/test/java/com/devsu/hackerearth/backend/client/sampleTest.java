package com.devsu.hackerearth.backend.client;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.*;

import java.util.Optional;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.devsu.hackerearth.backend.client.controller.ClientController;
import com.devsu.hackerearth.backend.client.model.Client;
import com.devsu.hackerearth.backend.client.model.dto.AccountCreatedRequest;
import com.devsu.hackerearth.backend.client.model.dto.AccountValidatedResponse;
import com.devsu.hackerearth.backend.client.model.dto.ClientDto;
import com.devsu.hackerearth.backend.client.repository.ClientRepository;
import com.devsu.hackerearth.backend.client.service.ClientService;
import com.devsu.hackerearth.backend.client.service.ClientServiceImpl;

@SpringBootTest
public class sampleTest {

	private ClientService clientService = mock(ClientService.class);
	private ClientController clientController = new ClientController(clientService);
    private ClientRepository clientRepository = mock(ClientRepository.class);
    private Queue<AccountCreatedRequest> requestQueue = new ConcurrentLinkedQueue<>(); 
    private Queue<AccountValidatedResponse> responseQueue = new ConcurrentLinkedQueue<>();
    private ClientServiceImpl clientServiceImpl = new ClientServiceImpl(clientRepository, null, requestQueue, responseQueue);

    @Test
    void createClientTest() {
        // Arrange
        ClientDto newClient = new ClientDto(1L, "Dni", "Name", "Password", "Gender", 1, "Address", "9999999999", true);
        ClientDto createdClient = new ClientDto(1L, "Dni", "Name", "Password", "Gender", 1, "Address", "9999999999", true);
        when(clientService.create(newClient)).thenReturn(createdClient);

        // Act
        ResponseEntity<ClientDto> response = clientController.create(newClient);

        // Assert
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals(createdClient, response.getBody());
    }

    @Test
    void testProcessAccountValidationRequestExist() {
        Long clientId = 1L;
        Long accountId = 2L;
        Client client = new Client();
        when(clientRepository.findById(clientId)).thenReturn(Optional.of(client));

        requestQueue.add(new AccountCreatedRequest(accountId, clientId));
        clientServiceImpl.processAccountValidationRequest();

        assertFalse(responseQueue.isEmpty());
        AccountValidatedResponse response = responseQueue.poll();
        assertEquals(accountId, response.getAccountId());
        assertEquals(clientId, response.getClientId());
        assertTrue(response.getValid());
    }

    @Test
    void testProcessAccountValidationRequestNotExist() {
        Long clientId = 1L;
        Long accountId = 2L;
        when(clientRepository.findById(clientId)).thenReturn(Optional.empty());

        requestQueue.add(new AccountCreatedRequest(accountId, clientId));
        clientServiceImpl.processAccountValidationRequest();

        assertFalse(responseQueue.isEmpty());
        AccountValidatedResponse response = responseQueue.poll();
        assertEquals(accountId, response.getAccountId());
        assertEquals(clientId, response.getClientId());
        assertFalse(response.getValid());
    }

    //Prueba de integración
    @Test
    void integrationProcessAccountValidationRequestExist() {
        Client client = new Client();
        client.setName("Henry Pérez");
        clientRepository.save(client);

        Long accountId = 1L;
        requestQueue.add(new AccountCreatedRequest(accountId, client.getId()));
        clientServiceImpl.processAccountValidationRequest();

        assertFalse(responseQueue.isEmpty());
        AccountValidatedResponse response = responseQueue.poll();
        assertEquals(accountId, response.getAccountId());
        assertEquals(client.getId(), response.getClientId());
        assertFalse(response.getValid());

    }
}
