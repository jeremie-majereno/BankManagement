package com.example.bankmanagement.customer.internal;

import com.example.bankmanagement.compte.api.dto.CreateAccountRequest;
import com.example.bankmanagement.customer.api.dto.CreateCustomerRequest;
import com.example.bankmanagement.customer.api.dto.CustomerResponse;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
class CustomerMapper {

    public Customer toCustomer(String customerNumber, CreateCustomerRequest request) {

        if (request == null || customerNumber == null || customerNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("invalid create customer");
        }

        return new Customer(
                customerNumber,
                request.firstName(),
                request.lastName(),
                request.email(),
                request.phoneNumber());
    }

    public CustomerResponse fromCustomer(Customer customer) {
        return new CustomerResponse(customer.getCustomerNumber(), customer.getFirstName(), customer.getLastName(), customer.getEmail());
    }


}
