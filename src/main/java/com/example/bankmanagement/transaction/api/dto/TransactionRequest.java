package com.example.bankmanagement.transaction.api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record TransactionRequest(
        @NotBlank
        String sourceAccountNumber,

        @NotBlank
        String destinationAccountNumber,

        @NotNull
        @Positive
        BigDecimal amount
) {
}
