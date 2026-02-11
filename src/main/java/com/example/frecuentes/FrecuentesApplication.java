package com.example.frecuentes;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan("com.example.frecuentes")
public class FrecuentesApplication {

	public static void main(String[] args) {
		SpringApplication.run(FrecuentesApplication.class, args);
	}

}
