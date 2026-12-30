package com.example.bankmanagement.security.internal;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;

@Entity
@Table(name = "usersSecurity")
@Getter
class User  {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull


    @Column(
            unique = true,
            nullable = false
    )
    @Email
    private String username;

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


    public User(String username, String password, Role role) {
        if (username == null || username.trim().isEmpty()) {
            throw new IllegalArgumentException("the username is empty");
        }

        if (password == null || password.trim().isEmpty()) {
            throw new IllegalArgumentException("the password is empty");
        }

        if (role == null){
            throw new IllegalArgumentException("Role is required");
        }


        this.username = username;
        this.password = password;
        this.role = role ;
        this.createTime = LocalDateTime.now();
    }


}

