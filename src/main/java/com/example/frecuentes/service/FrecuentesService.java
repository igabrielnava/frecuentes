package com.example.frecuentes.service;

import org.springframework.stereotype.Service;

import com.example.frecuentes.dto.FrecuentesResponse;
import com.example.frecuentes.dto.SolicitudFrecuentesConsultar;
import com.example.frecuentes.dto.SolicitudFrecuentesEditar;
import com.example.frecuentes.dto.SolicitudFrecuentesEliminar;
import com.example.frecuentes.dto.SolicitudFrecuentesInsertar;
import com.example.frecuentes.dto.SolicitudOracleFrecuentesEditar;

@Service
public interface FrecuentesService {
	
	public FrecuentesResponse insertar(SolicitudFrecuentesInsertar request);
	
	public FrecuentesResponse consultar(SolicitudFrecuentesConsultar request);
	
	default public FrecuentesResponse editar(SolicitudFrecuentesEditar request) {
		return null;}
	
	default public FrecuentesResponse editar(SolicitudOracleFrecuentesEditar request) {
		return null;}
	
	public FrecuentesResponse eliminar(SolicitudFrecuentesEliminar request);
	
	
}
