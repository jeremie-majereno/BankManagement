package com.example.bankmanagement.customer.internal;


import com.example.bankmanagement.customer.api.OperatorCustomer;
import com.example.bankmanagement.customer.api.dto.CreateCustomerRequest;
import com.example.bankmanagement.customer.api.dto.CustomerResponse;
import com.example.bankmanagement.customer.api.dto.EditEmailRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
class CustomerService implements OperatorCustomer {

    private final CustomerRepository repository;
    private final CustomerMapper mapper;

    @Transactional
    public CustomerResponse createCustomer(CreateCustomerRequest request) {

        final String customerNumber = UUID.randomUUID().toString();

        boolean checkCustomerNumber = repository.existsByCustomerNumber(customerNumber);
        boolean checkEmailIsUnique = repository.existsByEmail(request.email());

        if (checkCustomerNumber) {
            throw new IllegalArgumentException("this costumer : " + customerNumber + " is already esites");
        }

        if (checkEmailIsUnique) {
            throw new IllegalArgumentException("this customer with this email: " + request.email() + " exist");
        }

        Customer customer = mapper.toCustomer(customerNumber, request);
        Customer save = repository.save(customer);

        return mapper.fromCustomer(save);

    }

    @Transactional
    public CustomerResponse modificationEmail(EditEmailRequest request) {

        Customer customer = repository.findByCustomerNumber(request.customerNumber())
                .orElseThrow(() -> new IllegalArgumentException("this customer don't exits"));


        if (!customer.getEmail().equalsIgnoreCase(request.editEmail())) {

            if (request.editEmail() == null || request.editEmail().trim().isEmpty()) {
                throw new IllegalArgumentException("the input is empty");
            }

            boolean checkEmail = repository.existsByEmailAndCustomerNumberNot(request.editEmail(), request.customerNumber());

            if (checkEmail) {
                throw new IllegalArgumentException("this email : " + request.editEmail() + " is always used by a customer");
            }
            customer.editEmail(request.editEmail());
        } else {
            throw new IllegalArgumentException("the same email");
        }

        return mapper.fromCustomer(customer);

    }


    @Override
    public CustomerResponse getCustomerInfo(String customerNumber) {
        if (customerNumber == null || customerNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("the input is empty");
        }

        Customer customer = repository.findByCustomerNumber(customerNumber)
                .orElseThrow(() -> new IllegalArgumentException("this customer wiht this customer number : " + customerNumber + " don't exist"));

        return mapper.fromCustomer(customer);
    }


    public CustomerResponse findCustomer(String customerNumber) {
        return repository.findByCustomerNumber(customerNumber)
                .map(mapper::fromCustomer)
                .orElseThrow(()-> new IllegalArgumentException());
    }
}
