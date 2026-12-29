package com.example.bankmanagement.transaction.internal;


import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;


@Service
@RequiredArgsConstructor
public class TransactionFailureService {

    private final TransactionRepository repository;


    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void saveFailTransaction(
            String reference,
            BigDecimal amount,
            TransactionType type,
            String sourceAccountNumber,
            String destinationAccountNumber){


        switch (type){
            case DEPOSIT -> sourceAccountNumber = null;
            case WITHDRAWAL -> destinationAccountNumber = null;
            case TRANSFER -> {}
        }

        Transaction transaction = new Transaction(
                reference, amount, type, sourceAccountNumber, destinationAccountNumber);
            transaction.fail();
            repository.save(transaction);
    }


}
