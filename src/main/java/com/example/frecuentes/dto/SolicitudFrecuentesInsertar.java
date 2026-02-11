package com.example.frecuentes.dto;

import jakarta.validation.constraints.NotBlank;

public class SolicitudFrecuentesInsertar {
	
	@NotBlank(message = "La referencia es un campo requerido.")
	private String referencia;
	
	@NotBlank(message = "El id es un campo requerido.")
	private String idServicio;
	
	@NotBlank(message = "El nombre del servicio es un campo requerido.")
	private String nomServicio;
	
	@NotBlank(message = "El cliente es un campo requerido.")
	private String cliente;

	public String getReferencia() {
		return referencia;
	}

	public void setReferencia(String referencia) {
		this.referencia = referencia;
	}

	public String getIdServicio() {
		return idServicio;
	}

	public void setIdServicio(String idServicio) {
		this.idServicio = idServicio;
	}

	public String getNomServicio() {
		return nomServicio;
	}

	public void setNomServicio(String nomServicio) {
		this.nomServicio = nomServicio;
	}

	public String getCliente() {
		return cliente;
	}

	public void setCliente(String cliente) {
		this.cliente = cliente;
	}
	
}
