package com.example.bankmanagement.security.internal;


import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import javax.crypto.SecretKey;
import java.util.Date;

@Service
class JwtService {

    private final String jwtSecret;
    private final long accessTokenExpiration;
    private final long refreshTokenExpiration;



    JwtService(
            @Value("${app.jwt.secret}") String jwtSecret,
            @Value("${app.jwt.access-token-expiration}") long accessTokenExpiration,
            @Value("${app.jwt.refresh-token-expiration}") long refreshTokenExpiration
    ) {
        this.jwtSecret = jwtSecret;
        this.accessTokenExpiration = accessTokenExpiration;
        this.refreshTokenExpiration = refreshTokenExpiration;
    }



    public SecretKey signingKey() {
        byte[] keyBite = Decoders.BASE64.decode(jwtSecret);
        return Keys.hmacShaKeyFor(keyBite);
    }

    public String generatedRefreshToken(UserDetails userDetails){
        return generateToken(userDetails.getUsername(), null, null,"REFRESH", refreshTokenExpiration);
    }

    private String generateToken(
            String email,
            String userId,
            String role,
            String tokenType,
            long expirationTime
    ) {
        Date now = new Date();
        Date expiration = new Date(now.getTime() + expirationTime);

        var builder = Jwts.builder()
                .subject(email)
                .claim("tokenType", tokenType)
                .issuedAt(now)
                .expiration(expiration);

        if (userId != null) {
            builder.claim("userId", userId);
        }

        if (role != null) {
            builder.claim("role", role);
        }

        return builder
                .signWith(signingKey())
                .compact();
    }

    public String generetedToken(Authentication authentication) {
        CustomUserDetails user = (CustomUserDetails) authentication.getPrincipal();

        return generateToken(user.getUsername(),
                user.getUser().getId().toString(),
                user.getUser().getRole().toString(),
                "ACCESS",
                accessTokenExpiration
        )
        ;
    }


    public String getEmailByToken(String token) {
        return extractAllClaims(token).getSubject();
    }




    public Claims extractAllClaims(String token) {
        return Jwts.parser()
                .verifyWith(signingKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    public String getTokenType(String token){
        return extractAllClaims(token).get("tokenType", String.class);
    }


    public boolean isTokenValid(UserDetails user, String token,  String expectedType) {
        if (user == null || token == null || token.isBlank()) {
            return false;
        }

        try {
            String email = getEmailByToken(token);
            String tokenType = getTokenType(token);

            return email.equals(user.getUsername()) && expectedType.equals(tokenType);

        } catch (JwtException | IllegalArgumentException  e) {
            return false;
        }

    }


}
