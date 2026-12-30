
package com.example.bankmanagement.security.api.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import org.hibernate.validator.constraints.Length;

public record RegisterRequest(


        @NotBlank
        String fistName,

        @NotBlank
        String lastNmae,

        @NotBlank
        @Email
        String email,

        @NotBlank
        String password,


        @NotBlank
        @Length(max = 14)
        String phoneNumber
) {
}
