package com.example.frecuentes.service.impl;

import java.time.Duration;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import com.example.frecuentes.bean.IdempotencyRedisRecord;
import com.example.frecuentes.service.RedisIdempotencyService;
import com.fasterxml.jackson.databind.ObjectMapper;

@Service
public class RedisIdempotencyServiceImpl implements RedisIdempotencyService{
	
	private final StringRedisTemplate stringRedisTemplate;
	
	private final ObjectMapper objectMapper;
	
	@Value("${idempotency.ttl-seconds}")
	private long ttlSeconds;
	
	private String PREFIX = "idem:";
	
	public RedisIdempotencyServiceImpl(StringRedisTemplate stringRedisTemplate, ObjectMapper objectMapper) {
		this.stringRedisTemplate = stringRedisTemplate;
		this.objectMapper = objectMapper;
	}

	@Override
	public IdempotencyRedisRecord get(String key) {
		try {
			String value = stringRedisTemplate.opsForValue().get(key);
			if(value == null) {
				return null;
			}
			return objectMapper.readValue(value, IdempotencyRedisRecord.class);
		}
		catch(Exception e) {
			throw new RuntimeException(e);
		}
	}

	@Override
	public boolean tryStartProcessing(String key, String requestBody) {
		IdempotencyRedisRecord idempotencyRedisRecord = new IdempotencyRedisRecord();
		idempotencyRedisRecord.setStatus("PROCESSING");
		idempotencyRedisRecord.setRequestBody(requestBody);
		
		String value;
		try {
			value = objectMapper.writeValueAsString(idempotencyRedisRecord);
			
			Boolean success = stringRedisTemplate.opsForValue()
					.setIfAbsent(PREFIX + key, value, Duration.ofSeconds(ttlSeconds));
			
			return Boolean.TRUE.equals(success);
		}
		catch(Exception e) {
			throw new RuntimeException(e);
		}
	}

	@Override
	public void complete(String key, String responseBody, int httpStatus) {
		IdempotencyRedisRecord idempotencyRedisRecord = new IdempotencyRedisRecord();
		idempotencyRedisRecord.setStatus("COMPLETED");
		idempotencyRedisRecord.setRequestBody(responseBody);
		idempotencyRedisRecord.setHttpStatus(httpStatus);
		String value;
		try {
			value = objectMapper.writeValueAsString(idempotencyRedisRecord);
			stringRedisTemplate.opsForValue()
				.set(PREFIX + key, value, Duration.ofSeconds(ttlSeconds));
		}
		catch(Exception e) {
			throw new RuntimeException(e);
		}
	}
	
}
