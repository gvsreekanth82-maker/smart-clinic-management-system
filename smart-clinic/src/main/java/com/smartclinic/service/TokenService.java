package com.smartclinic.service;

public interface TokenService {

    String generateToken(String email);

    boolean validateToken(String token);

    String extractEmail(String token);
}