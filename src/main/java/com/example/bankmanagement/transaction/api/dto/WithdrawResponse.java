package com.example.bankmanagement.transaction.api.dto;

import java.math.BigDecimal;

public record WithdrawResponse(
        String reference,
        BigDecimal amount,
        String status
) {
}
