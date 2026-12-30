package com.example.bankmanagement.security1.internal;



import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;

import java.time.LocalDateTime;

@Entity
@Table(name = "users_security")
@Getter
class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;



    @NotNull
    @Column(
            unique = true,
            nullable = false
    )
    @Email
    private String email;

    @NotNull
    @Column(nullable = false)
    private String password;

    @Enumerated(EnumType.STRING)
    @NotNull
    @Column(nullable = false)
    private Role role;

    @NotNull
    @Column(nullable = false)
    private LocalDateTime createTime;

    public User() {
    }


    public User(String email, String password) {
        if (email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException("the email is empty");
        }

        if (password == null || password.trim().isEmpty()) {
            throw new IllegalArgumentException("the password is empty");
        }


        this.email = email;
        this.password = password;
        this.role = Role.CUSTOMER;
        this.createTime = LocalDateTime.now();
    }

}
