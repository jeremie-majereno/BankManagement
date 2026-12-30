package com.example.bankmanagement.compte.internal;


import com.example.bankmanagement.compte.api.dto.AccountResponse;
import com.example.bankmanagement.compte.api.dto.CreateAccountRequest;
import com.example.bankmanagement.compte.api.dto.UpdateAccount;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/accounts")
class AccountController {

    private final AccountService service;
    //get find

    @GetMapping("/{accountNumber}")
    public ResponseEntity<AccountResponse> findAccont(@PathVariable String accountNumber) {
        return ResponseEntity.ok(service.findAccount(accountNumber));
    }


    //update
    @PatchMapping("/{accountNumber}/status")
    public ResponseEntity<Void> updateStatus(
            @PathVariable String accountNumber,
           @Valid @RequestBody UpdateAccount updateAccount) {
       service.updateAccount(accountNumber,updateAccount);

       return ResponseEntity.noContent().build();
    }

    //creation
    @PostMapping()
    public ResponseEntity<AccountResponse> creationAccount(@Valid @RequestBody CreateAccountRequest request){

        AccountResponse response = service.createAccount(request);

        return  ResponseEntity.status(HttpStatus.CREATED).body(response);
    }


    @GetMapping("/test-auth")
    public ResponseEntity<String> testAuthentication() {
        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        return ResponseEntity.ok(
                "Authenticated user: " + authentication.getName()
        );
    }

}
