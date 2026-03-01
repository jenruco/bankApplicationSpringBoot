package com.devsu.hackerearth.backend.account.model.mapper;

import java.util.List;

import org.mapstruct.Mapper;

import com.devsu.hackerearth.backend.account.model.Transaction;
import com.devsu.hackerearth.backend.account.model.dto.TransactionDto;

@Mapper(componentModel = "spring")
public interface TransactionMapper {
    TransactionDto toDto(Transaction entity);
    Transaction toEntity(TransactionDto dto);
    List<TransactionDto> toDtoList(List<Transaction> entities);
}
