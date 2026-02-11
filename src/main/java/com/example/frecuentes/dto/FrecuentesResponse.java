package com.example.frecuentes.dto;

import com.example.frecuentes.bean.Response;

public class FrecuentesResponse extends Response{
	
	private ResultadoFrecuentes resultado;

	public ResultadoFrecuentes getResultado() {
		return resultado;
	}

	public void setResultado(ResultadoFrecuentes resultado) {
		this.resultado = resultado;
	}
	
}
