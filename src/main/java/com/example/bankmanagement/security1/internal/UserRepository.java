package com.example.bankmanagement.security1.internal;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

interface UserRepository extends JpaRepository<User , Long> {

    Optional<User> findByEmail(String email);
    boolean existsByUsername(String username);
}
