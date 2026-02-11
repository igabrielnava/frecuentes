package com.example.frecuentes.excepciones;

public class FrecuentesExcepcion extends RuntimeException{

	private static final long serialVersionUID = 88132564345232538L;
	
	public FrecuentesExcepcion(String mensaje) {
		super(mensaje);
	}

}
