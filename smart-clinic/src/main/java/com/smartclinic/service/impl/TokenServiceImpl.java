package com.smartclinic.service.impl;

import com.smartclinic.service.TokenService;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;


@Service
public class TokenServiceImpl implements TokenService {


    @Value("${jwt.secret}")
    private String secret;


    @Value("${jwt.expiration}")
    private long expiration;



    @Override
    public String generateToken(String email) {


        return Jwts.builder()

                .setSubject(email)

                .setIssuedAt(new Date())

                .setExpiration(
                        new Date(
                                System.currentTimeMillis()
                                        + expiration))

                .signWith(getKey())

                .compact();
    }




    private SecretKey getKey(){

        return Keys.hmacShaKeyFor(
                secret.getBytes());

    }




    @Override
    public boolean validateToken(
            String token){

        try {

            Jwts.parserBuilder()

                    .setSigningKey(getKey())

                    .build()

                    .parseClaimsJws(token);


            return true;


        } catch(Exception e){

            return false;

        }

    }





    @Override
    public String extractEmail(
            String token){


        Claims claims =
                Jwts.parserBuilder()

                        .setSigningKey(getKey())

                        .build()

                        .parseClaimsJws(token)

                        .getBody();


        return claims.getSubject();

    }

}