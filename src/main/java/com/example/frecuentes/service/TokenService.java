package com.example.frecuentes.service;

public interface TokenService {
	
	public void saveToken(String token, String username, long expiration);
	
	public boolean isTokenValid(String token);
	
	public void deleteToken(String token);
	
}
