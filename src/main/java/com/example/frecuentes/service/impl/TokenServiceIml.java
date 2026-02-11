package com.example.frecuentes.service.impl;

import java.util.concurrent.TimeUnit;

import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import com.example.frecuentes.service.TokenService;

@Service
public class TokenServiceIml implements TokenService{
	
	private final RedisTemplate<String, String> redisTemplate;
	
	public TokenServiceIml(RedisTemplate<String, String> redisTemplate) {
		this.redisTemplate = redisTemplate;
	}

	@Override
	public void saveToken(String token, String username, long expiration) {
		redisTemplate.opsForValue()
			.set(token, username, expiration, TimeUnit.MILLISECONDS);
	}

	@Override
	public boolean isTokenValid(String token) {
		return Boolean.TRUE.equals(redisTemplate.hasKey(token));
	}

	@Override
	public void deleteToken(String token) {
		redisTemplate.delete(token);
		
	}
	
}
