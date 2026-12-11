package com.example.studentmanagement.Service;

import java.util.Base64;
import java.util.Date;

import javax.crypto.SecretKey;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;


@Service
public class JwtService 
{
    //application properties se secret key read
    @Value("${jwt.secret}")
    private String secretKey;

    //application properties se token expiration time read hoga
    @Value("${jwt.expiration}")
    private Long expiration;

    //secret key ko jwt signing key me convert karege
    private SecretKey getSignKey()
    {
        byte[] keyBytes = Base64.getDecoder().decode(secretKey);

        return Keys.hmacShaKeyFor(keyBytes);
    }


    //jwt token generate karne ke liye method
    public String generateToken(String email)
    {
        return Jwts.builder()
                .subject(email)
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + expiration))
                .signWith(getSignKey())
                .compact();
    }

    //token se email extract karne ke liye method
    public String extractEmail(String token)
    {
        return Jwts.parser()
                .verifyWith(getSignKey())
                .build()
                .parseSignedClaims(token)
                .getPayload()
                .getSubject();
    }

    //check if the token is expired or not
    private boolean isTokenExpired(String token)
    {
        return Jwts.parser()
                .verifyWith(getSignKey())
                .build()
                .parseSignedClaims(token)
                .getPayload()
                .getExpiration()
                .before(new Date());
    }


    public boolean validateToken(String token, String email)
    {
        String tokenEmail=extractEmail(token);

        return tokenEmail.equals(email) && !isTokenExpired(token);

    }


}   

    


