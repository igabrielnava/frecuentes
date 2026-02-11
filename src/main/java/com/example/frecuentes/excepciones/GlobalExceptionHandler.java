package com.example.frecuentes.excepciones;

import java.util.Arrays;
import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import com.example.frecuentes.bean.FrecuentesResponse;


@RestControllerAdvice
public class GlobalExceptionHandler {
	
	private FrecuentesResponse frecuentesResponse;
	
	List<String> errores;
	
	@ExceptionHandler(FrecuentesExcepcion.class)
	public ResponseEntity<FrecuentesResponse> handleRuntime(RuntimeException e){
		
		frecuentesResponse = new FrecuentesResponse();
		frecuentesResponse.setFolio(UUID.randomUUID().toString());
		frecuentesResponse.setCodigo("-400");
		frecuentesResponse.setDetalles(Arrays.asList(e.getMessage()));
		
		return ResponseEntity
				.status(HttpStatus.CONFLICT)
				.body(frecuentesResponse);
	}
	
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<FrecuentesResponse> manejarValidaciones(MethodArgumentNotValidException e){
		
		errores = e.getBindingResult().getFieldErrors()
			.stream()
			.map(error -> error.getField() + ": " + error.getDefaultMessage())
			.toList();
		
		frecuentesResponse = new FrecuentesResponse();
		frecuentesResponse.setFolio(UUID.randomUUID().toString());
		frecuentesResponse.setCodigo("-400");
		frecuentesResponse.setDetalles(errores);
		
		return ResponseEntity
				.status(HttpStatus.BAD_REQUEST)
				.body(frecuentesResponse);
	}
	
	@ExceptionHandler(HttpMessageNotReadableException.class)
	public ResponseEntity<FrecuentesResponse> manejarError(HttpMessageNotReadableException e){
		frecuentesResponse = new FrecuentesResponse();
		frecuentesResponse.setFolio(UUID.randomUUID().toString());
		frecuentesResponse.setCodigo("400");
		frecuentesResponse.setDetalles(Arrays.asList("El body de la petición es obligatorio o está mal formado"));
		return ResponseEntity
				.status(HttpStatus.BAD_REQUEST)
				.body(frecuentesResponse);
	}
	
	@ExceptionHandler(NoResourceFoundException.class)
	public ResponseEntity<FrecuentesResponse> manejarRecursoNoEncontrado(NoResourceFoundException e){
		frecuentesResponse = new FrecuentesResponse();
		frecuentesResponse.setCodigo("500");
		frecuentesResponse.setFolio(UUID.randomUUID().toString());
		frecuentesResponse.setMensaje("Error en el api");
		frecuentesResponse.setDetalles(List.of("El endpoint solicitado no existe " + e.getMessage()));
		
		return ResponseEntity
				.status(HttpStatus.NOT_FOUND)
				.body(frecuentesResponse);
	}
	
	@ExceptionHandler(HttpRequestMethodNotSupportedException.class)
	public ResponseEntity<FrecuentesResponse> manejarMetodoNoSoportado(HttpRequestMethodNotSupportedException e){
		frecuentesResponse = new FrecuentesResponse();
		frecuentesResponse.setCodigo(HttpStatus.METHOD_NOT_ALLOWED.toString());
		frecuentesResponse.setFolio(UUID.randomUUID().toString());
		frecuentesResponse.setMensaje("Metodo no soportado");
		frecuentesResponse.setDetalles(List.of("El metodo " + e.getMethod() + " No esta permitido para este endpoint."));
		
		return ResponseEntity
				.status(HttpStatus.METHOD_NOT_ALLOWED)
				.body(frecuentesResponse);
	}
	
}
