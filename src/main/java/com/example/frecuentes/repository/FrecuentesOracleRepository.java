package com.example.frecuentes.repository;

import java.util.List;

import org.springframework.stereotype.Component;

import com.example.frecuentes.dto.Frecuente;
import com.example.frecuentes.dto.FrecuentesResponse;
import com.example.frecuentes.dto.ResultadoFrecuentes;
import com.example.frecuentes.entity.FrecuentesEntityOracle;

import jakarta.persistence.EntityManager;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.StoredProcedureQuery;
import jakarta.transaction.Transactional;

@Component
public class FrecuentesOracleRepository {
	
	@PersistenceContext
	private EntityManager entityManager;
	
	@Transactional
	public FrecuentesResponse insertarServicio(FrecuentesEntityOracle entity) {
		StoredProcedureQuery query = entityManager.createStoredProcedureQuery("insertar_servicio");
		
		query.registerStoredProcedureParameter("p_referencia", String.class, ParameterMode.IN);
		query.registerStoredProcedureParameter("p_idServicio", String.class, ParameterMode.IN);
		query.registerStoredProcedureParameter("p_nomServicio", String.class, ParameterMode.IN);
		query.registerStoredProcedureParameter("p_cliente", String.class, ParameterMode.IN);
		query.registerStoredProcedureParameter("p_activa", String.class, ParameterMode.IN);
		
		query.registerStoredProcedureParameter("status", Integer.class, ParameterMode.OUT);
		query.registerStoredProcedureParameter("mensaje", String.class, ParameterMode.OUT);
		
		query.setParameter("p_referencia", entity.getReferencia());
		query.setParameter("p_idServicio", entity.getIdServicio());
		query.setParameter("p_nomServicio", entity.getNomServicio());
		query.setParameter("p_cliente", entity.getCliente());
		query.setParameter("p_activa", "true");
		
		query.execute();
		
		Integer status = (Integer) query.getOutputParameterValue("status");
		String mensaje = (String) query.getOutputParameterValue("mensaje");
		System.out.println(status + " : " + mensaje);
		
		FrecuentesResponse response = new FrecuentesResponse();
		response.setCodigo(status.toString());
		response.setMensaje(mensaje);
		
		return response;
		
	}
	
	@Transactional
	public FrecuentesResponse consultarServicios(FrecuentesEntityOracle entity) {
		StoredProcedureQuery query = entityManager.createStoredProcedureQuery("consultar_servicio");
		
		query.registerStoredProcedureParameter("p_cliente", String.class, ParameterMode.IN);
		query.registerStoredProcedureParameter("p_cursor", void.class, ParameterMode.REF_CURSOR);
		query.registerStoredProcedureParameter("status", Integer.class, ParameterMode.OUT);
		query.registerStoredProcedureParameter("mensaje", String.class, ParameterMode.OUT);
		
		query.setParameter("p_cliente", entity.getCliente());
		
		query.execute();
		
		Integer status = (Integer) query.getOutputParameterValue("status");
		String mensaje = (String) query.getOutputParameterValue("mensaje");
		
		FrecuentesResponse response = new FrecuentesResponse();
		response.setCodigo(status.toString());
		response.setMensaje(mensaje);
		if(status == 0) {
			List<Frecuente> listaFrecuentes = query.getResultList();
			ResultadoFrecuentes resultado = new ResultadoFrecuentes();
			resultado.setFrecuente(listaFrecuentes);
			response.setResultado(resultado);
		}
		
		return response;
		
	}
	
	@Transactional
	public FrecuentesResponse editarSErvicio(FrecuentesEntityOracle entity) {
		StoredProcedureQuery query = entityManager.createStoredProcedureQuery("editar_servicio");
		
		query.registerStoredProcedureParameter("p_cliente", String.class, ParameterMode.IN);
		query.registerStoredProcedureParameter("p_referencia", String.class, ParameterMode.IN);
		query.registerStoredProcedureParameter("p_nomServicio", String.class, ParameterMode.IN);
		
		query.registerStoredProcedureParameter("status", Integer.class, ParameterMode.OUT);
		query.registerStoredProcedureParameter("mensaje", String.class, ParameterMode.OUT);
		
		query.setParameter("p_cliente", entity.getCliente());
		query.setParameter("p_referencia", entity.getReferencia());
		query.setParameter("p_nomServicio", entity.getNomServicio());
		
		query.execute();
		
		Integer status = (Integer) query.getOutputParameterValue("status");
		String mensaje = (String) query.getOutputParameterValue("mensaje");
		
		FrecuentesResponse response = new FrecuentesResponse();
		response.setCodigo(status.toString());
		response.setMensaje(mensaje);
		
		return response;
	}
	
}
