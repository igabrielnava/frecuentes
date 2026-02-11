package com.example.frecuentes.service.impl;

import java.security.Key;
import java.util.Date;

import org.springframework.stereotype.Component;

import com.example.frecuentes.service.JwtService;

import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtServiceImpl implements JwtService {
	
	private static final long EXPIRATION_TIME = 1000 * 60 * 60;
	private static final String SECRET_KEY = "dfdgdkfgjkdf8ertetergfdrtr54ter3434343";

	@Override
	public String generateToken(String username) {
		return Jwts.builder()
				.setSubject(username)
				.setIssuedAt(new Date())
				.setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
				.signWith(getrsigninKey())
				.compact();
	}

	@Override
	public String extractUsername(String token) {
		return Jwts.parserBuilder()
				.setSigningKey(getrsigninKey())
				.build()
				.parseClaimsJws(token)
				.getBody()
				.getSubject();
		
	}

	@Override
	public boolean isTokenValid(String token, String username) {
		return extractUsername(token).equals(username) && !isTokenExpired(token);
	}
	
	public boolean isTokenExpired(String token){
		return Jwts.parserBuilder()
				.setSigningKey(getrsigninKey())
				.build()
				.parseClaimsJws(token)
				.getBody()
				.getExpiration()
				.before(new Date());
		
	}
	
	private Key getrsigninKey() {
		return Keys.hmacShaKeyFor(SECRET_KEY.getBytes());
	}
	
	public boolean validarToken(String token) {
		try {
			Jwts.parserBuilder()
				.setSigningKey(getrsigninKey())
				.build()
				.parseClaimsJws(token);
			return true;
		}
		catch(JwtException | IllegalArgumentException e) {
			return false;
		}
	}

}
