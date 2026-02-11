package com.example.frecuentes.dto;

import jakarta.validation.constraints.NotBlank;

public class SolicitudOracleFrecuentesEditar {
	
	@NotBlank(message = "El campo cliente es un campo requerido.")
	private String cliente;
	
	@NotBlank(message = "El campo referencia es un campo requerido.")
	private String referencia;
	
	@NotBlank(message = "El campo nombre servicio es un campo requerido")
	private String nomServicio;

	public String getCliente() {
		return cliente;
	}

	public void setCliente(String cliente) {
		this.cliente = cliente;
	}

	public String getReferencia() {
		return referencia;
	}

	public void setReferencia(String referencia) {
		this.referencia = referencia;
	}

	public String getNomServicio() {
		return nomServicio;
	}

	public void setNomServicio(String nomServicio) {
		this.nomServicio = nomServicio;
	}
	
}
