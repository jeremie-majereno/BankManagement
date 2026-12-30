package com.example.bankmanagement.security.internal;


import com.example.bankmanagement.customer.api.dto.CreateCustomerRequest;
import com.example.bankmanagement.security.api.UserRegistractration;
import com.example.bankmanagement.security.api.dto.LoginRequest;
import com.example.bankmanagement.security.api.dto.LoginResponse;
import com.example.bankmanagement.security.api.dto.RegisterRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
class AuthService  implements UserRegistractration {

    private final AuthenticationManager manager;
    private  final JwtService service;
    private final PasswordEncoder passwordEncoder;
    private final  UserRepository repository;

    public LoginResponse login(LoginRequest request){
        Authentication authentication = manager.authenticate(
                new UsernamePasswordAuthenticationToken(request.email(), request.password())
                   );

        String token = service.generetedToken(authentication);
        UserDetails userDetails = (UserDetails) authentication.getPrincipal();
        String refresh = service.generatedRefreshToken(userDetails);
        return new LoginResponse(token, refresh);
    }

    public void register(RegisterRequest request){

        if(repository.existsByUsername(request.email())){
            throw new IllegalArgumentException("Email already exists");
        }



        String encodePassword = passwordEncoder.encode(request.password());

        User user = new User(
                request.email(),
                encodePassword,
                Role.CUSTOMER
        );

        repository.save(user);
    }


    @Override
    public CreateCustomerRequest request() {

        return new CreateCustomerRequest();
    }
}
