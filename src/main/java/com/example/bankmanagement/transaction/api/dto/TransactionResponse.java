package com.example.bankmanagement.transaction.api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record TransactionResponse(
        @NotBlank
        String reference,

        @NotNull
        @Positive
        BigDecimal amount,

        @NotNull
        String status
) {
}
