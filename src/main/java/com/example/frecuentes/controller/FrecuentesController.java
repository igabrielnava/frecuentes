package com.example.frecuentes.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.frecuentes.anotaciones.Clean;
import com.example.frecuentes.bean.FrecuentesResponse;
import com.example.frecuentes.dto.SolicitudFrecuentesConsultar;
import com.example.frecuentes.dto.SolicitudFrecuentesEditar;
import com.example.frecuentes.dto.SolicitudFrecuentesEliminar;
import com.example.frecuentes.dto.SolicitudFrecuentesInsertar;
import com.example.frecuentes.service.impl.FrecuentesServiceImpl;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/frecuentes/")
public class FrecuentesController {
	
	private FrecuentesServiceImpl frecuentesServiceImpl;
	
	public FrecuentesController(FrecuentesServiceImpl frecuentesServiceImpl) {
		this.frecuentesServiceImpl = frecuentesServiceImpl;
	}
	
	@Operation(summary = "Insertar frecuente")
	@ApiResponses(value = {
			@ApiResponse(responseCode = "200", description = "Usuario agregado.",
					content = @Content(mediaType = "application/json", schema = @Schema(implementation = FrecuentesResponse.class))
					)
	})
	
	@Clean
	@PostMapping("insertar")
	public ResponseEntity<Object> insertar(@Valid @RequestBody SolicitudFrecuentesInsertar request){
		
		return ResponseEntity
				.status(HttpStatus.OK)
				.body(frecuentesServiceImpl.insertar(request));	
	}
	
	@Clean
	@PostMapping("consultar")
	public ResponseEntity<Object> consultar(@Valid @RequestBody SolicitudFrecuentesConsultar request){
		
		return ResponseEntity
				.status(HttpStatus.OK)
				.body(frecuentesServiceImpl.consultar(request));
	}
	
	@PutMapping("editar")
	public ResponseEntity<Object> editar(@Valid @RequestBody SolicitudFrecuentesEditar request){
		
		return ResponseEntity
				.status(HttpStatus.ACCEPTED)
				.body(frecuentesServiceImpl.editar(request));
	}
	
	@DeleteMapping("eliminar")
	public ResponseEntity<Object> eliminar(@Valid @RequestBody SolicitudFrecuentesEliminar request){
		
		return ResponseEntity
				.status(HttpStatus.ACCEPTED)
				.body(frecuentesServiceImpl.eliminar(request));
	}
	
}
