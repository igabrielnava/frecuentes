package com.example.frecuentes.filtros;

import java.io.IOException;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.web.util.ContentCachingRequestWrapper;
import org.springframework.web.util.ContentCachingResponseWrapper;

import com.example.frecuentes.bean.IdempotencyRedisRecord;
import com.example.frecuentes.service.impl.RedisIdempotencyServiceImpl;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class RedisIdempotencyFilter extends OncePerRequestFilter{
	
	private final RedisIdempotencyServiceImpl redisIdempotencyServiceImpl;
	
	public RedisIdempotencyFilter(RedisIdempotencyServiceImpl redisIdempotencyServiceImpl) {
		this.redisIdempotencyServiceImpl = redisIdempotencyServiceImpl;
	}

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		
		if(!"POST".equals(request.getMethod())) {
			filterChain.doFilter(request, response);
			return;
		}
		String key = request.getHeader("Idempotency-key");
		
		if(key == null || key.isBlank()) {
			filterChain.doFilter(request, response);
			return;
		}
		
//		String requestBody = request.getReader()
//				.lines().reduce("", (a, b) -> a + b);
		
		IdempotencyRedisRecord idempotencyRedisRecord = redisIdempotencyServiceImpl.get(key);
		
		if(idempotencyRedisRecord != null) {
			if("COMPLETED".equals(idempotencyRedisRecord.getStatus())) {
				response.setStatus(idempotencyRedisRecord.getHttpStatus());
				response.getWriter().write(idempotencyRedisRecord.getResponseBody());
				return;
			}
			
			if("PROCESSING".equals(idempotencyRedisRecord.getStatus())) {
				response.setStatus(HttpStatus.CONFLICT.value());
				response.getWriter().write("Request already processing.");
				return;
			}
		}
		
		ContentCachingRequestWrapper wrapperRequest = new ContentCachingRequestWrapper(request);
		
		String requestBody = new String(
				wrapperRequest.getContentAsByteArray(),
				wrapperRequest.getCharacterEncoding()
				);
		
		boolean started = redisIdempotencyServiceImpl.tryStartProcessing(key, requestBody);
		if(!started) {
			response.setStatus(HttpStatus.CONFLICT.value());
			response.getWriter().write("Duplicate request.");
			return;
		}
		
		
		
		ContentCachingResponseWrapper  wrappedResponse = new ContentCachingResponseWrapper (response);
		
		filterChain.doFilter(wrapperRequest, wrappedResponse);
		
		
		
		String responseBody = new String(
				wrappedResponse.getContentAsByteArray(),
				wrappedResponse.getCharacterEncoding()
				);
		redisIdempotencyServiceImpl.complete(key, responseBody, wrappedResponse.getStatus());
		wrappedResponse.copyBodyToResponse();
		
	}

}
