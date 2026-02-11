package com.example.frecuentes.dto;

import jakarta.validation.constraints.NotBlank;

public class SolicitudFrecuentesEliminar {
	
	@NotBlank(message = "El campo id es requerido")
	private String id;

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}
	
}
