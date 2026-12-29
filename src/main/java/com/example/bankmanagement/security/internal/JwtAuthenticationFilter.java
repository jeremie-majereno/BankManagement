package com.example.bankmanagement.security.internal;

import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.JwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Arrays;


@Component
@RequiredArgsConstructor
@Slf4j
class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtService service;
    private final CustomUserDetailsService detailsService;

    public String extraTokenHeader(HttpServletRequest request) {
        String header = request.getHeader("Authorization");
        if (header != null && header.startsWith("Bearer ")) {
            return header.substring(7);
        }

        return null;
    }

    public String extraToken(HttpServletRequest request) {
        if (request.getCookies() != null) {
            return Arrays.stream(request.getCookies())
                    .filter(cookie -> "access_token".equals(cookie.getName()))
                    .map(Cookie::getValue)
                    .findFirst()
                    .orElseGet(() -> extraTokenHeader(request));
        }
        return extraTokenHeader(request);
    }


    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {

        String token = extraToken(request);

        if (token == null){
           filterChain.doFilter(request,response);
           return;
        }

            try {

                String email = service.getEmailByToken(token);

                if ( SecurityContextHolder.getContext().getAuthentication() == null) {

                    UserDetails userDetails = detailsService.loadUserByUsername(email);

                    if (userDetails.isEnabled()
                            && service.isTokenValid(userDetails, token, "ACCESS")) {

                        UsernamePasswordAuthenticationToken authenticationToken =
                                new UsernamePasswordAuthenticationToken(
                                        userDetails, null, userDetails.getAuthorities()

                                );

                        authenticationToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                        SecurityContextHolder.getContext().setAuthentication(authenticationToken);

                    }
                }
            } catch (ExpiredJwtException e) {
                SecurityContextHolder.clearContext();
                log.warn("Token expiré pour {}", request.getRequestURI());

            } catch (JwtException | IllegalArgumentException
                     | UsernameNotFoundException e) {
                SecurityContextHolder.clearContext();
                log.warn("Token invalide pour {}", request.getRequestURI());
            }


        filterChain.doFilter(request, response);

    }
}
