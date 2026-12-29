package com.example.bankmanagement.compte.internal;


import com.example.bankmanagement.compte.api.AccountStatus;
import com.example.bankmanagement.compte.api.dto.AccountResponse;
import com.example.bankmanagement.compte.api.dto.CreateAccountRequest;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
class AccountMapper {

    Account toEntity(CreateAccountRequest request) {
       return new Account(
               request.accountNumber(),
               request.initialBalance(),
               LocalDateTime.now(),
               Status.valueOf(request.accountStatus().name())
       );
    }

    AccountResponse fromEntity(Account account ){
        return new AccountResponse(
                account.getId(),
                account.getAccountNumber(),
                account.getBalance(),
                account.getCreationDate(),
               AccountStatus.valueOf(account.getStatut().name())
        );
    }
}
