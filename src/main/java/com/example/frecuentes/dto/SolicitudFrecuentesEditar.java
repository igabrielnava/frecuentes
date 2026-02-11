package com.example.frecuentes.dto;

import jakarta.validation.constraints.NotBlank;

public class SolicitudFrecuentesEditar {
	
	@NotBlank(message = "El campo id es un campo requerido.")
	private String id;
	
	@NotBlank(message = "El campo nombre servicio es un campo requedido.")
	private String nomServicio;

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getNomServicio() {
		return nomServicio;
	}

	public void setNomServicio(String nomServicio) {
		this.nomServicio = nomServicio;
	}
	
}
