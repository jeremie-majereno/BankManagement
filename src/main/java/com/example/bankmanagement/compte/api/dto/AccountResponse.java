package com.example.bankmanagement.compte.api.dto;

import com.example.bankmanagement.compte.api.AccountStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record AccountResponse(

        Long id,
        String accountNumber,
        BigDecimal balance,
        LocalDateTime creationDate,
        AccountStatus status
) {}
