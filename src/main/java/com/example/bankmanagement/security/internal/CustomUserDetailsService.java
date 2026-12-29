package com.example.bankmanagement.security.internal;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
class CustomUserDetailsService  implements UserDetailsService {

    private final UserRepository  repository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return repository.findByUsername(username)
                .map(CustomUserDetails::new)
                .orElseThrow(()-> new UsernameNotFoundException("this customer with this email :" + username + " don't exist"));

    }
}
