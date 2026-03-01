package com.devsu.hackerearth.backend.account.repository;

import java.util.Date;

public interface ClientIdAndDateRangeProjection {
    Date getDate();

    String getAccountNumber();

    String getAccountType();

    Double getInitialAmount();

    Boolean getActive();

    String getTransactionType();

    Double getTransactionAmount();

    Double getTransactionBalance();
}
