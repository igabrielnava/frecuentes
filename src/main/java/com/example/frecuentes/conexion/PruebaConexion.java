package com.example.frecuentes.conexion;

import org.springframework.boot.CommandLineRunner;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.stereotype.Component;

@Component
public class PruebaConexion implements CommandLineRunner{
	
	private final MongoTemplate mongoTemplate;
	
	public PruebaConexion(MongoTemplate mongoTemplate) {
		this.mongoTemplate = mongoTemplate;
	}

	@Override
	public void run(String... args) throws Exception {
		
		System.out.println("Conectando a mongo");
		System.out.println("Nombre de la base de datos" + mongoTemplate.getDb().getName());
		System.out.println("Colecciones " + mongoTemplate.getCollectionNames());
		
	}

}
