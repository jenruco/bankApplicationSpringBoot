package com.devsu.hackerearth.backend.account.repository;

import java.util.Date;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.devsu.hackerearth.backend.account.model.Transaction;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    @Query("select t.date as date, " + 
           "a.number as accountNumber, " +
           "a.type as accountType, " +
           "a.initialAmount as initialAmount, " +
           "a.active as active, " +
           "t.type as transactionType, " +
           "t.amount as transactionAmount, " +
           "t.balance as transactionBalance " +
           "FROM Transaction t inner join Account a on t.accountId = a.id " + 
           "WHERE a.clientId = :clientId " +
           "AND t.date BETWEEN :dateTransactionStart " +
           "AND :dateTransactionEnd " +
           "ORDER BY accountNumber, date"
        )
    List<ClientIdAndDateRangeProjection> findByClientIdAndDateRange(
            @Param("clientId") Long clientId,
            @Param("dateTransactionStart") Date dateTransactionStart,
            @Param("dateTransactionEnd") Date dateTransactionEnd);

    List<Transaction> findByAccountId(Long id);
}
