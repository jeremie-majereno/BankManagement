package com.example.bankmanagement.compte.internal;

import com.example.bankmanagement.compte.api.AccountStatus;
import jakarta.persistence.*;
import jakarta.persistence.EnumType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.LocalDateTime;


@Entity
@Table(
        uniqueConstraints = {
                @UniqueConstraint(columnNames = "account_number")
        }
)
@Getter
class Account {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @NotBlank
    @Column(name = "account_number")
    private  String accountNumber;

    private BigDecimal balance;

    @Column(nullable = false)
    private LocalDateTime creationDate;

    @NotNull
    @Enumerated(EnumType.STRING)
    private Status statut;

    protected Account() {
    }

    public Account(String accountNumber, BigDecimal balance, LocalDateTime now, Status statut) {
        if (accountNumber == null || accountNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("invalid input");
        }

        if (balance == null || balance.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("invalid input solde");
        }
        this.accountNumber = accountNumber;
        this.creationDate = now;
        this.balance = balance;
        this.statut = statut;
    }


    public void setStatut(Status statut) {
        this.statut = statut;
    }


    public void deposit(BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("impossible");
        }
       balance=  balance.add(amount);
    }

    public void withdraw(BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException(" invalid input impossible");
        }
        if (amount.compareTo(balance)> 0){
            throw new IllegalArgumentException("impossible because the balance is inssufissant");
        }

       balance=  balance.subtract(amount);
    }
}
