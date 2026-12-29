package com.example.bankmanagement.security.internal;


import com.example.bankmanagement.security.api.dto.LoginRequest;
import com.example.bankmanagement.security.api.dto.LoginResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
class AuthService {

    private final AuthenticationManager manager;
    private  final JwtService service;

    public LoginResponse login(LoginRequest request){
        Authentication authentication = manager.authenticate(
                new UsernamePasswordAuthenticationToken(request.email(), request.password())
                   );

        String token = service.generetedToken(authentication);


        UserDetails userDetails = (UserDetails) authentication.getPrincipal();
        String refresh = service.generatedRefreshToken(userDetails);
        return new LoginResponse(token, refresh);
    }

}
