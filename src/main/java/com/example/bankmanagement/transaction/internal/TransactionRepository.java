package com.example.bankmanagement.transaction.internal;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

interface TransactionRepository extends JpaRepository<Transaction,Long> {

        Optional<Transaction> findByReference (String reference);
}
