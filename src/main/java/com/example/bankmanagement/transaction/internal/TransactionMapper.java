package com.example.bankmanagement.transaction.internal;


import com.example.bankmanagement.transaction.api.dto.DepositRequest;
import com.example.bankmanagement.transaction.api.dto.TransactionRequest;
import com.example.bankmanagement.transaction.api.dto.WithdrawRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
class TransactionMapper {


    public Transaction DepositRequestToTransaction(String reference, DepositRequest request) {

        return new Transaction(
                reference, request.amount(), TransactionType.DEPOSIT, null, request.accountNumber()
        );
    }

    public Transaction WithDrawRequestToTransaction(String reference, WithdrawRequest request) {

        return new Transaction(
                reference, request.amount(), TransactionType.WITHDRAWAL, request.accountNumber(), null
        );
    }


    public Transaction toTransaction(String reference, TransactionRequest request){
        return new Transaction(
                reference, request.amount(), TransactionType.TRANSFER, request.sourceAccountNumber(), request.destinationAccountNumber()

        );
    }


}
