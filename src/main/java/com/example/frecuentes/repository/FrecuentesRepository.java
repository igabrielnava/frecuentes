package com.example.frecuentes.repository;

import java.util.List;

import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Repository;

import com.example.frecuentes.entity.FrecuentesEntity;
import com.example.frecuentes.excepciones.FrecuentesExcepcion;
import com.mongodb.client.result.UpdateResult;

@Repository
public class FrecuentesRepository {
	
	private MongoTemplate mongoTemplate;
	
	public FrecuentesRepository(MongoTemplate mongoTemplate) {
		this.mongoTemplate = mongoTemplate;
	}
	
	public int insertar(FrecuentesEntity frecuentesEntity) {
		
		try {
			frecuentesEntity.setActiva("true");
			mongoTemplate.insert(frecuentesEntity);
		}
		catch(Exception e) {
			throw new FrecuentesExcepcion("Error al insertar.");
		}
		
		return 0;
		
	}
	
	public List<FrecuentesEntity> consultar(FrecuentesEntity frecuentesEntity) {
		Query query = new Query();
		query.addCriteria(Criteria.where("cliente").is(frecuentesEntity.getCliente())
				.and("activa").is("true"));
		List<FrecuentesEntity> frecuentes = mongoTemplate.find(query, FrecuentesEntity.class);
		if(!frecuentes.isEmpty()) {
			return frecuentes;
		}
		throw new FrecuentesExcepcion("Ho hay frecuentes.");
	}
	
	public String editar(FrecuentesEntity frecuentesEntity) {
		Query query = new Query();
		query.addCriteria(Criteria.where("_id").is(frecuentesEntity.getId()));
		Update update = new Update();
		update.set("nomServicio", frecuentesEntity.getNomServicio());
		UpdateResult result = mongoTemplate.updateFirst(query, update, FrecuentesEntity.class);
		if(result.getMatchedCount() == 0) {
			throw new FrecuentesExcepcion("No hay nada que actualizar");
		}
		return "200";
		
	}
	
	public String eliminar(FrecuentesEntity frecuentesEntity) {
		Query query = new Query();
		query.addCriteria(Criteria.where("id").is(frecuentesEntity.getId()));
		Update update = new Update();
		update.set("activa", "false");
		UpdateResult result = mongoTemplate.updateFirst(query, update, FrecuentesEntity.class);
		if(result.getMatchedCount() == 0) {
			throw new FrecuentesExcepcion("No hay nada que eliminar");
		}
		return "200";
	}
	
	public boolean existe(FrecuentesEntity request) {
		Query query = new Query();
		query.addCriteria(Criteria.where("referencia").is(request.getReferencia()));
		return mongoTemplate.exists(query, "frecuentes");
	}
	

}
