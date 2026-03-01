package com.devsu.hackerearth.backend.account.model.mapper;

import java.util.List;

import org.mapstruct.Mapper;

import com.devsu.hackerearth.backend.account.model.Account;
import com.devsu.hackerearth.backend.account.model.dto.AccountDto;

@Mapper(componentModel = "spring")
public interface AccountMapper {
    AccountDto toDto(Account entity);
    Account toEntity(AccountDto dto);
    List<AccountDto> toDtoList(List<Account> accounts);
}
