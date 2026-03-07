package com.example.frecuentes.service.impl;

import org.springframework.stereotype.Service;

import com.example.frecuentes.service.CircuitBreakerService;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;

@Service
public class CircuitBreakerServiceImpl implements CircuitBreakerService{

	@Override
	@CircuitBreaker(name="miServicio", fallbackMethod = "fallback")
	public String llamadaServicioExterno() {
		if(false) {
			throw new RuntimeException("Error en servicio externo");
		}
		return "Respuesta Correcta";
	}
	
	public String fallback(Throwable t) {
		return "Servicio no disponible, respuesta alternativa";
	}

}
