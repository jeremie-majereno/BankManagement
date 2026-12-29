package com.example.bankmanagement.compte.api;

import java.math.BigDecimal;

public interface AccountOperations {

    void withdraw(String accountNumber, BigDecimal amount);

    void deposit(String accountNumber, BigDecimal amount);
}

