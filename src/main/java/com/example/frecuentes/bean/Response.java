package com.example.frecuentes.bean;

import java.util.List;

import io.swagger.v3.oas.annotations.media.Schema;

public class Response {
	
	@Schema(description = "Usuario agregado correctamente.", example = "Operacion exitosa.")
	private String mensaje;
	
	private String codigo;
	@Schema(description = "Folio de la operación", example = "3434343")
	private String folio;
	
	private List<String> detalles;

	public String getMensaje() {
		return mensaje;
	}

	public void setMensaje(String mensaje) {
		this.mensaje = mensaje;
	}

	public String getCodigo() {
		return codigo;
	}

	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}

	public String getFolio() {
		return folio;
	}

	public void setFolio(String folio) {
		this.folio = folio;
	}

	public List<String> getDetalles() {
		return detalles;
	}

	public void setDetalles(List<String> detalles) {
		this.detalles = detalles;
	}
	
}
