
package com.example.bankmanagement.transaction.internal;

import com.example.bankmanagement.compte.api.AccountOperations;
import com.example.bankmanagement.transaction.api.dto.DepositRequest;
import com.example.bankmanagement.transaction.api.dto.TransactionRequest;
import com.example.bankmanagement.transaction.api.dto.WithdrawRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
class TransactionExecutionService {

    private final TransactionRepository repository;
    private final AccountOperations accountOperations;
    private final TransactionMapper mapper;

    @Transactional
    public void executeDeposit(
            String reference,
            DepositRequest request ) {
        Transaction transaction =
                mapper.DepositRequestToTransaction(reference, request);

        repository.save(transaction);

        accountOperations.deposit(
                request.accountNumber(),
                request.amount()
        );

        transaction.complete();
    }

    @Transactional
    public void executeWithdraw(String reference, WithdrawRequest request){
        Transaction transaction =
                mapper.WithDrawRequestToTransaction(reference, request);

        repository.save(transaction);

        accountOperations.withdraw(
                request.accountNumber(),
                request.amount()
        );

        transaction.complete();
    }

    @Transactional
    public void executeTransaction(String reference, TransactionRequest request){
        Transaction transaction =
                mapper.toTransaction(reference, request);

        repository.save(transaction);

        if(request.destinationAccountNumber().equalsIgnoreCase(request.sourceAccountNumber())){
            throw new RuntimeException("Source and destination accounts must be different");
        }


        accountOperations.withdraw(
                request.sourceAccountNumber(),
                request.amount()
        );

        accountOperations.deposit(
                request.destinationAccountNumber(),
                request.amount()
        );

        transaction.complete();
    }
}
