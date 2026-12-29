package com.example.bankmanagement.customer.api.dto;

public record CustomerResponse(
        String customerNumber,
        String firstName,
        String lastName,
        String email
) {
}
