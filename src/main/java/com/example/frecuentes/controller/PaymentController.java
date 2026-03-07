package com.example.frecuentes.controller;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/payments")
public class PaymentController {
	
	@PostMapping
	public ResponseEntity<Map<String, Object>> createPayment(@RequestBody Map<String, Object> request) throws InterruptedException {
		
		Thread.sleep(3000);
		
		Map<String, Object> response = new HashMap<>();
		response.put("transacionId", UUID.randomUUID().toString());
		response.put("status", "SUCCESS");
		response.put("amount", request.get("amount"));
		
		return ResponseEntity
				.status(HttpStatus.CREATED)
				.body(response);
		
	}
	
}
