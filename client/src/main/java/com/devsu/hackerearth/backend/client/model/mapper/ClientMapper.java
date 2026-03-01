package com.devsu.hackerearth.backend.client.model.mapper;

import java.util.List;

import org.mapstruct.Mapper;

import com.devsu.hackerearth.backend.client.model.Client;
import com.devsu.hackerearth.backend.client.model.dto.ClientDto;

@Mapper(componentModel = "spring")
public interface ClientMapper {
    ClientDto toDto(Client entity);
    Client toEntity(ClientDto dto);
    List<ClientDto> toDtoList(List<Client> entities);
}
