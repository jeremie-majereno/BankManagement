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

import static org.aspectj.weaver.tools.cache.SimpleCacheFactory.enabled;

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

    @Column(nullable = false)
    private boolean enabled = false;

    public User() {
    }


    public User(String username, Role role) {
        if (username == null || username.trim().isEmpty()) {
            throw new IllegalArgumentException("the username is empty");
        }


        if (role == null){
            throw new IllegalArgumentException("Role is required");
        }


        this.username = username;
        this.role = role ;
        this.createTime = LocalDateTime.now();
    }

    public void activate (String password){
        if (password == null || password.isBlank()) {
            throw new IllegalArgumentException("Password hash is required");
        }

        if (enabled) {
            throw new IllegalStateException("User is already activated");
        }

        this.password = password;
        this.enabled = true;
    }


}

