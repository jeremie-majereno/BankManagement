package com.example.bankmanagement.transaction.internal;


import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(
        uniqueConstraints = {
                @UniqueConstraint(columnNames = "reference")
        }
)
@Getter
class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @Column(nullable = false, unique = true)
    private String reference;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TransactionType type;

    @NotNull
    @Positive
    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal amount;

    @NotNull
    @Column(nullable = false)
    private LocalDateTime transactionDate;


    private String destinationAccountNumber;

    private String sourceAccountNumber;


    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TransactionStatus status;

    protected Transaction() {
    }

    protected Transaction(
            String reference,
            BigDecimal amount,
            TransactionType type,
            String sourceAccountNumber,
            String destinationAccountNumber
    ) {

        // Validate reference
        if (reference == null || reference.isBlank()) {
            throw new IllegalArgumentException(
                    "Transaction reference must not be empty"
            );
        }

        // Validate transaction type
        if (type == null) {
            throw new IllegalArgumentException(
                    "Transaction type must not be null"
            );
        }

        // Validate amount
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException(
                    "Transaction amount must be greater than zero"
            );
        }

        // Validate transfer
        if (type == TransactionType.TRANSFER) {

            if (sourceAccountNumber == null || sourceAccountNumber.isBlank()) {
                throw new IllegalArgumentException(
                        "Source account number must not be empty"
                );
            }

            if (destinationAccountNumber == null || destinationAccountNumber.isBlank()) {
                throw new IllegalArgumentException(
                        "Destination account number must not be empty"
                );
            }

//            if (sourceAccountNumber.equals(destinationAccountNumber)) {
//                throw new RuntimeException(
//                        "Source and destination accounts must be different"
//                );
//            }
        }

        // Validate deposit
        if (type == TransactionType.DEPOSIT) {

            if (destinationAccountNumber == null || destinationAccountNumber.isBlank()) {
                throw new IllegalArgumentException(
                        "Destination account number must not be empty"
                );
            }

            if (sourceAccountNumber != null) {
                throw new IllegalArgumentException(
                        "A deposit must not have a source account"
                );
            }
        }

        // Validate withdrawal
        if (type == TransactionType.WITHDRAWAL) {

            if (sourceAccountNumber == null || sourceAccountNumber.isBlank()) {
                throw new IllegalArgumentException(
                        "Source account number must not be empty"
                );
            }

            if (destinationAccountNumber != null) {
                throw new IllegalArgumentException(
                        "A withdrawal must not have a destination account"
                );
            }
        }

        // Initialize transaction
        this.reference = reference;
        this.type = type;
        this.amount = amount;
        this.transactionDate = LocalDateTime.now();
        this.sourceAccountNumber = sourceAccountNumber;
        this.destinationAccountNumber = destinationAccountNumber;
        this.status = TransactionStatus.PENDING;
    }


    public void complete() {
        if (status != TransactionStatus.PENDING) {
            throw new IllegalArgumentException(
                    "Only pending transactions can be completed"
            );
        }

        this.status = TransactionStatus.COMPLETED;
    }

    public void fail() {
        if (status != TransactionStatus.PENDING) {
            throw new IllegalArgumentException(
                    "Only pending transactions can be fail"
            );
        }
        this.status = TransactionStatus.FAILED;
    }
}
