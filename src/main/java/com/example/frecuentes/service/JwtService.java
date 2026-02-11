package com.example.frecuentes.service;

public interface JwtService {
	
	public String generateToken(String username);
	
	public String extractUsername(String token);
	
	public boolean isTokenValid(String token, String username);
	
	public boolean isTokenExpired(String token);
	
}
