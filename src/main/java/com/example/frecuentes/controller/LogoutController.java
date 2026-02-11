package com.example.frecuentes.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.frecuentes.service.TokenService;

@RestController
public class LogoutController {
	
	private TokenService tokenService;
	
	@PostMapping("/logout")
	public ResponseEntity<Object> logouot(@RequestBody String token){
		tokenService.deleteToken(token);
		return ResponseEntity
				.status(HttpStatus.OK)
				.body("logout exitoso");
	}
	
}
