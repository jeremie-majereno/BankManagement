package com.example.bankmanagement.customer.api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record EditEmailRequest(

        @NotBlank
        @NotNull
        String customerNumber,

        @NotBlank
        @NotNull
        String editEmail
) {
}
