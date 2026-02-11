package com.example.frecuentes.service.impl;

import java.util.Arrays;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.example.frecuentes.dto.Frecuente;
import com.example.frecuentes.dto.FrecuentesResponse;
import com.example.frecuentes.dto.ResultadoFrecuentes;
import com.example.frecuentes.dto.SolicitudFrecuentesConsultar;
import com.example.frecuentes.dto.SolicitudFrecuentesEditar;
import com.example.frecuentes.dto.SolicitudFrecuentesEliminar;
import com.example.frecuentes.dto.SolicitudFrecuentesInsertar;
import com.example.frecuentes.entity.FrecuentesEntity;
import com.example.frecuentes.excepciones.FrecuentesExcepcion;
import com.example.frecuentes.repository.FrecuentesRepository;
import com.example.frecuentes.service.FrecuentesService;

@Service
public class FrecuentesServiceImpl implements FrecuentesService {
	
private FrecuentesRepository frecuentesRespository;
	
	
	public FrecuentesServiceImpl(FrecuentesRepository frecuentesRepository) {
		
		this.frecuentesRespository = frecuentesRepository;
		
	}
	
	@Override
	public FrecuentesResponse insertar(SolicitudFrecuentesInsertar request) {
		
		FrecuentesEntity frecuentes = requestToEntity(request);
		if(existe(request)) {
			throw new FrecuentesExcepcion("Ya existe la frecuente");
		}
		frecuentesRespository.insertar(frecuentes);
		FrecuentesResponse frecuentesResponse = new FrecuentesResponse();
		frecuentesResponse.setCodigo("200");
		frecuentesResponse.setFolio(UUID.randomUUID().toString());
		frecuentesResponse.setDetalles(Arrays.asList("Frecuente guardada."));
		
		return frecuentesResponse;
	}
	
	@Override
	public FrecuentesResponse consultar(SolicitudFrecuentesConsultar request) {
		FrecuentesEntity frecuentes = new FrecuentesEntity();
		frecuentes.setCliente(request.getCliente());
		com.example.frecuentes.dto.FrecuentesResponse frecuentesResponse = new com.example.frecuentes.dto.FrecuentesResponse();
		
		ResultadoFrecuentes resultadoFrecuentes = new ResultadoFrecuentes();
		List<Frecuente> listaFrecuentes = frecuentesRespository.consultar(frecuentes).stream()
			.map(
					f -> {
						Frecuente frecuente = new Frecuente();
						frecuente.setActiva(Boolean.parseBoolean(f.getActiva()));
						frecuente.setIdServicio(f.getIdServicio());
						frecuente.setReferencia(f.getReferencia());
						frecuente.setNomServicio(f.getNomServicio());
						frecuente.setId(f.getId());
						return frecuente;
					}
				).toList();
		
		resultadoFrecuentes.setFrecuente(listaFrecuentes);
		frecuentesResponse.setResultado(resultadoFrecuentes);
		frecuentesResponse.setCodigo("200");
		frecuentesResponse.setFolio(UUID.randomUUID().toString());
		frecuentesResponse.setMensaje("Operacion exitosa");
		return frecuentesResponse;
	}
	
	@Override
	public FrecuentesResponse editar(SolicitudFrecuentesEditar request){
		FrecuentesEntity frecuentes = requestToEntity(request);
		String resultado = frecuentesRespository.editar(frecuentes);
		com.example.frecuentes.dto.FrecuentesResponse response = new com.example.frecuentes.dto.FrecuentesResponse();
		response.setMensaje("Frecuente editada");
		response.setFolio(UUID.randomUUID().toString());
		response.setCodigo(resultado);
		
		return response; 
	}
	
	@Override
	public FrecuentesResponse eliminar(SolicitudFrecuentesEliminar request){
		FrecuentesEntity frecuentes = requestToEntity(request);
		com.example.frecuentes.dto.FrecuentesResponse response = new com.example.frecuentes.dto.FrecuentesResponse();
		String resultado = frecuentesRespository.eliminar(frecuentes);
		response.setCodigo(resultado);
		response.setMensaje("Frecuente eliminada");
		response.setFolio(UUID.randomUUID().toString());
		return response;
	}
	
	private boolean existe(SolicitudFrecuentesInsertar request) {
		FrecuentesEntity frecuentes = requestToEntity(request);
		return frecuentesRespository.existe(frecuentes);
	}
	
	private FrecuentesEntity requestToEntity(SolicitudFrecuentesInsertar request) {
		FrecuentesEntity frecuentes = new FrecuentesEntity();
		frecuentes.setIdServicio(request.getIdServicio());
		frecuentes.setNomServicio(request.getNomServicio());
		frecuentes.setCliente(request.getCliente());
		
		frecuentes.setReferencia(request.getReferencia());
		return frecuentes;
	}
	
	private FrecuentesEntity requestToEntity(SolicitudFrecuentesEditar request) {
		FrecuentesEntity frecuentes = new FrecuentesEntity();
		frecuentes.setNomServicio(request.getNomServicio());
		frecuentes.setId(request.getId());
		return frecuentes;
	}
	
	private FrecuentesEntity requestToEntity(SolicitudFrecuentesEliminar request) {
		FrecuentesEntity frecuentes = new FrecuentesEntity();
		frecuentes.setId(request.getId());
		return frecuentes;
	}
	
}
