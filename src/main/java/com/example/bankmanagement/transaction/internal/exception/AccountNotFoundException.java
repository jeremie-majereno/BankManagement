package com.example.bankmanagement.transaction.internal.exception;

public class AccountNotFoundException extends RuntimeException {

    private final String acountNumber;

    public AccountNotFoundException(String acountNumber){
        super("this account number :" + acountNumber + "don't found");
        this.acountNumber= acountNumber;
    }

    public String getAcountNumber() {
        return acountNumber;
    }
}
