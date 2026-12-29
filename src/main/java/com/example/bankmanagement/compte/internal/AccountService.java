package com.example.bankmanagement.compte.internal;


import com.example.bankmanagement.compte.api.AccountOperations;
import com.example.bankmanagement.compte.api.AccountStatus;
import com.example.bankmanagement.compte.api.dto.AccountResponse;
import com.example.bankmanagement.compte.api.dto.CreateAccountRequest;
import com.example.bankmanagement.compte.api.dto.UpdateAccount;
import com.example.bankmanagement.compte.internal.exception.AccountAlreadyExistsException;
import com.example.bankmanagement.compte.internal.exception.AccountNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
class AccountService  implements AccountOperations {

    private final AccountRepository accountRepository;
    private final AccountMapper mapper;

    @Transactional
    public AccountResponse createAccount(CreateAccountRequest request) {
        boolean checkAccountExist = accountRepository.existsByAccountNumber(request.accountNumber());

        if (checkAccountExist){
            throw new AccountAlreadyExistsException("this account already exist");
        }

        Account newAccount = mapper.toEntity(request);
        Account saveAccount = accountRepository.save(newAccount);
        return mapper.fromEntity(saveAccount);
    }

    @Transactional
    public void updateStatus(String accountNumber, AccountStatus status) {

        var account = accountRepository.findByAccountNumber(accountNumber).orElseThrow(
                () -> new AccountNotFoundException("this account don't exist"));

        account.setStatut(Status.valueOf(status.name()));


    }

    @Transactional(readOnly = true)
    public AccountResponse findAccount(String accountNumber) {

        return accountRepository.findByAccountNumber(accountNumber).map(mapper::fromEntity)
                .orElseThrow(() -> new AccountNotFoundException("this account don't exist"));

    }

    @Transactional
    public AccountResponse updateAccount(String accountNumber,UpdateAccount request) {

        Account updateAccount = accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(()->new AccountNotFoundException("this account don't exist"));

        updateAccount.setStatut(Status.valueOf(request.accountStatus().name()));

        return mapper.fromEntity(updateAccount);
    }

    @Transactional
    @Override
    public void withdraw(String accountNumber, BigDecimal amount) {
        Account account = accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(()-> new AccountNotFoundException(
                        "account not found" + accountNumber
                ));

        account.withdraw(amount);
    }


    @Transactional
    @Override
    public void deposit(String accountNumber, BigDecimal amount) {
        Account account = accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(()-> new AccountNotFoundException(
                        "account not found" + accountNumber
                ));

        account.deposit(amount);
    }


}
