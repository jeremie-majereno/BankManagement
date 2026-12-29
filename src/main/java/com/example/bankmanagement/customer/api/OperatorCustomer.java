package com.example.bankmanagement.customer.api;

import com.example.bankmanagement.customer.api.dto.CustomerResponse;

public interface OperatorCustomer {

    CustomerResponse getCustomerInfo(String customerNumber);

}
