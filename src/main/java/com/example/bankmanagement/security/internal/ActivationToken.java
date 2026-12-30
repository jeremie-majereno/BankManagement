package com.example.bankmanagement.security.internal;


import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Entity
@Getter
public class ActivationToken {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String token;

    @ManyToOne
    private User user;

    private LocalDateTime expiresAt;

    private boolean used;


}
