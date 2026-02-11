package com.example.frecuentes.dto;

import jakarta.validation.constraints.NotBlank;

public class SolicitudFrecuentesConsultar {
	
	@NotBlank(message = "El cliente es un campo requerido.")
	private String cliente;

	public String getCliente() {
		return cliente;
	}

	public void setCliente(String cliente) {
		this.cliente = cliente;
	}
	
}
