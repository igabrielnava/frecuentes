package com.example.frecuentes.service;

import org.springframework.stereotype.Service;

@Service
public interface CircuitBreakerService {
	
	public String llamadaServicioExterno();
	
}
