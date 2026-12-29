package com.example.bankmanagement.compte.api.dto;

import com.example.bankmanagement.compte.api.AccountStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;

public record CreateAccountRequest(
        @NotBlank
        String accountNumber,

        @NotNull
        @PositiveOrZero
        BigDecimal initialBalance,

        @NotNull
        AccountStatus accountStatus) {
}
