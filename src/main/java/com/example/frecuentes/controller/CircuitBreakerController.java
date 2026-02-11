package com.example.frecuentes.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.frecuentes.service.impl.CircuitBreakerServiceImpl;

@RestController
public class CircuitBreakerController {
	
	private final CircuitBreakerServiceImpl circuitBreakerServiceImpl;
	
	public CircuitBreakerController(CircuitBreakerServiceImpl circuitBreakerServiceImpl) {
		this.circuitBreakerServiceImpl = circuitBreakerServiceImpl;
	}
	
	@PostMapping("/prueba")
	public ResponseEntity<Object> prueba(){
		return ResponseEntity
				.status(HttpStatus.OK)
				.body(circuitBreakerServiceImpl.llamadaServicioExterno());
	}
	
}
