package com.example.frecuentes.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.frecuentes.dto.SolicitudFrecuentesConsultar;
import com.example.frecuentes.dto.SolicitudFrecuentesInsertar;
import com.example.frecuentes.dto.SolicitudOracleFrecuentesEditar;
import com.example.frecuentes.service.impl.FrecuentesServiceOracleImpl;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/oracle/frecuentes/")
public class FrecuentesOracleController {
	
	private FrecuentesServiceOracleImpl frecuentesServiceOracleImpl;
	
	public FrecuentesOracleController(FrecuentesServiceOracleImpl frecuentesServiceOracleImpl) {
		this.frecuentesServiceOracleImpl = frecuentesServiceOracleImpl;
	}
	
	@PostMapping("insertar")
	public ResponseEntity<Object> insertar(@Valid @RequestBody SolicitudFrecuentesInsertar request){
		return ResponseEntity
				.status(HttpStatus.OK)
				.body(frecuentesServiceOracleImpl.insertar(request));
	}
	
	@PostMapping("consultar")
	public ResponseEntity<Object> consultar(@Valid @RequestBody SolicitudFrecuentesConsultar request){
		return ResponseEntity
				.status(HttpStatus.OK)
				.body(frecuentesServiceOracleImpl.consultar(request));
	}
	
	@PutMapping("editar")
	public ResponseEntity<Object> editar(@Valid @RequestBody SolicitudOracleFrecuentesEditar request){
		return ResponseEntity
				.status(HttpStatus.OK)
				.body(frecuentesServiceOracleImpl.editar(request));
	}

}
