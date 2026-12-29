package com.example.bankmanagement.compte.api.dto;

import com.example.bankmanagement.compte.api.AccountStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record UpdateAccount(

        @NotNull
        AccountStatus accountStatus
) {
}
