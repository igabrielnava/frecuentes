package com.example.frecuentes.service;

import com.example.frecuentes.bean.IdempotencyRedisRecord;

public interface RedisIdempotencyService {
	
	public IdempotencyRedisRecord get(String key);
	
	public boolean tryStartProcessing(String key, String requestBody);
	
	public void complete(String key, String responseBody, int httpStatus);
	
}
