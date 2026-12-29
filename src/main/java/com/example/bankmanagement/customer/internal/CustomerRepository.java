package com.example.bankmanagement.customer.internal;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

interface CustomerRepository  extends JpaRepository<Customer , Long> {
    boolean existsByCustomerNumber(String customerNumber);
    boolean existsByEmail(String email);

   Optional<Customer>  findByEmail(String originalEmail);

    Optional<Customer> findByCustomerNumber(String customerNumber);

    boolean existsByEmailAndCustomerNumberNot(String email, String customerNumber);
}
