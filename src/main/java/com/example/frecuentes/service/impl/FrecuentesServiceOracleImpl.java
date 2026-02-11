package com.example.frecuentes.service.impl;

import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.example.frecuentes.dto.FrecuentesResponse;
import com.example.frecuentes.dto.SolicitudFrecuentesConsultar;
import com.example.frecuentes.dto.SolicitudFrecuentesEliminar;
import com.example.frecuentes.dto.SolicitudFrecuentesInsertar;
import com.example.frecuentes.dto.SolicitudOracleFrecuentesEditar;
import com.example.frecuentes.entity.FrecuentesEntityOracle;
import com.example.frecuentes.repository.FrecuentesOracleRepository;
import com.example.frecuentes.service.FrecuentesService;

@Service
public class FrecuentesServiceOracleImpl implements FrecuentesService{
	
	private FrecuentesOracleRepository frecuentesOracleRepository;
	
	public FrecuentesServiceOracleImpl(FrecuentesOracleRepository frecuentesOracleRepository) {
		this.frecuentesOracleRepository = frecuentesOracleRepository;
	}

	@Override
	public FrecuentesResponse insertar(SolicitudFrecuentesInsertar request) {
		
		Optional<SolicitudFrecuentesInsertar> aux = Optional.ofNullable(request);
		FrecuentesEntityOracle entity = aux.map(dto -> {
			FrecuentesEntityOracle auxEntity = new FrecuentesEntityOracle();
			auxEntity.setCliente(dto.getCliente());
			auxEntity.setIdServicio(dto.getIdServicio());
			auxEntity.setNomServicio(dto.getNomServicio());
			auxEntity.setReferencia(dto.getReferencia());
			return auxEntity;
			
			
		}).orElse(null);
		
		FrecuentesResponse response = frecuentesOracleRepository.insertarServicio(entity);
		response.setFolio(UUID.randomUUID().toString());
		return response;
	}

	@Override
	public FrecuentesResponse consultar(SolicitudFrecuentesConsultar request) {
		Optional<SolicitudFrecuentesConsultar> aux = Optional.ofNullable(request);
		FrecuentesEntityOracle entity = aux.map(dto -> {
			FrecuentesEntityOracle auxEntity = new FrecuentesEntityOracle();
			auxEntity.setCliente(dto.getCliente());
			return auxEntity;
		}).orElse(null);
		
		FrecuentesResponse response = frecuentesOracleRepository.consultarServicios(entity);
		response.setFolio(UUID.randomUUID().toString());
		return response;
	}

	@Override
	public FrecuentesResponse editar(SolicitudOracleFrecuentesEditar request) {
		Optional<SolicitudOracleFrecuentesEditar> aux = Optional.ofNullable(request);
		FrecuentesEntityOracle entity = aux.map(dto -> {
			FrecuentesEntityOracle auxEntity = new FrecuentesEntityOracle();
			auxEntity.setCliente(request.getCliente());
			auxEntity.setReferencia(request.getReferencia());
			auxEntity.setNomServicio(request.getNomServicio());
			return auxEntity;
		}).orElse(null);
		FrecuentesResponse response = frecuentesOracleRepository.editarSErvicio(entity);
		response.setFolio(UUID.randomUUID().toString());
		return response;
	}

	@Override
	public com.example.frecuentes.dto.FrecuentesResponse eliminar(SolicitudFrecuentesEliminar request) {
		// TODO Auto-generated method stub
		return null;
	}

}
