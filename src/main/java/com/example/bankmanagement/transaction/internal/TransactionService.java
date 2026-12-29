package com.example.bankmanagement.transaction.internal;


import com.example.bankmanagement.compte.api.AccountOperations;
import com.example.bankmanagement.transaction.api.dto.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
class TransactionService {

    private final TransactionRepository repository;
    private final AccountOperations accountOperations;
    private final TransactionFailureService failureService;
    private final TransactionMapper mapper;
    private final TransactionExecutionService executionService;



    public DepositResponse deposit(DepositRequest request){

        String reference = UUID.randomUUID().toString();
      //  String status = "Succefull";

        try {
            executionService.executeDeposit(reference, request);
        } catch (Exception e) {
            failureService.saveFailTransaction(
                    reference,
                    request.amount(),
                    TransactionType.DEPOSIT,
                    null,
                    request.accountNumber()
            );

            throw e;
        }

        return new DepositResponse(reference, request.amount(),"succfull");

    }


    public WithdrawResponse withdraw(WithdrawRequest request){
        String reference = UUID.randomUUID().toString();

        try{
            executionService.executeWithdraw(reference, request);
        } catch (RuntimeException e) {

            failureService.saveFailTransaction(
                    reference,
                    request.amount(),
                    TransactionType.WITHDRAWAL,
                    request.accountNumber(),
                    null
            );
            throw e;

        }

        return new WithdrawResponse(reference, request.amount(), "Succfull");
    }


    public TransactionResponse transaction(TransactionRequest request) {

        String reference = UUID.randomUUID().toString();

        try{
            executionService.executeTransaction(reference, request);
        }catch (RuntimeException e){
            failureService.saveFailTransaction(
                    reference,
                    request.amount(),
                    TransactionType.TRANSFER,
                    request.sourceAccountNumber(),
                    request.destinationAccountNumber());
            throw e;
        }

        return new TransactionResponse(reference, request.amount(), "succefull");
    }



}
