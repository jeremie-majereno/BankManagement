package com.example.bankmanagement.customer.internal;


import com.example.bankmanagement.customer.api.dto.CreateCustomerRequest;
import com.example.bankmanagement.customer.api.dto.CustomerResponse;
import com.example.bankmanagement.customer.api.dto.EditEmailRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/customer/")
class CustomerController {

    private final CustomerService service;


    @PostMapping("/create")
    public ResponseEntity<CustomerResponse> createCustomer(@Valid @RequestBody CreateCustomerRequest request){
        CustomerResponse response = service.createCustomer(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @PostMapping("/edit-email")
    public ResponseEntity<CustomerResponse> editEmail(@Valid @RequestBody EditEmailRequest request){

        CustomerResponse response = service.modificationEmail(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @GetMapping("/{customerNumber}")
    public ResponseEntity<CustomerResponse> findCustomer(@PathVariable String customerNumber){

        CustomerResponse response = service.findCustomer(customerNumber);

        return ResponseEntity.ok(response);
    }


}
