package com.example.bankmanagement.customer.internal;


import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import org.hibernate.validator.constraints.Length;

import java.time.LocalDateTime;

@Entity
@Table()
@Getter
class Customer {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @NotBlank
    @Column(unique = true)
    private String customerNumber ;

    @NotBlank
    private String firstName ;
    @NotBlank
    private String lastName ;

    @NotBlank
    @Column(unique = true)
    @Email
    private String email;

    @NotBlank
    @Column(unique = true)
    private String phoneNumber;

    @NotNull
    private LocalDateTime creationDate;



    protected Customer(String customerNumber, String firstName, String lastName, String email, String phoneNumber){
        if(customerNumber==null || customerNumber.trim().isEmpty()){
            throw new IllegalArgumentException("invalid input custumer number");
        }
        if(firstName==null || firstName.trim().isEmpty()){
            throw new IllegalArgumentException("invalid input firstname");
        }
        if(lastName==null || lastName.trim().isEmpty()){
            throw new IllegalArgumentException("invalid input lastName");
        }
        if(email==null || email.trim().isEmpty() || !email.contains("@")){
            throw new IllegalArgumentException("invalid input email");
        }
        if(phoneNumber==null || phoneNumber.trim().isEmpty()){
            throw new IllegalArgumentException("invalid input phone number");
        }

        this.customerNumber = customerNumber;
        this.firstName= firstName;
        this.lastName = lastName;
        this.email=email;
        this.phoneNumber = phoneNumber;
        this.creationDate = LocalDateTime.now();
    };

    public void editEmail(String  email){
        if(email==null || email.trim().isEmpty() || !email.contains("@")){
            throw new IllegalArgumentException("invalid input email");
        }
        this.email = email;
    }
}
