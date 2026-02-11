package com.example.frecuentes.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.frecuentes.bean.LoginRequest;
import com.example.frecuentes.service.TokenService;
import com.example.frecuentes.service.impl.JwtServiceImpl;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/auth")
public class AuthController {
	
	@Autowired
	private JwtServiceImpl jwtServiceImpl;
	
	@Autowired
	private TokenService tokenService;
	
	@PostMapping("/login")
	public ResponseEntity<Object> auth(@Valid @RequestBody LoginRequest request){
		if("user".equals(request.getUsername()) && "password".equals(request.getPassword())) {
			String token = jwtServiceImpl.generateToken(request.getUsername());
			tokenService.saveToken(token, request.getUsername(), 3600000);
			return ResponseEntity.ok(token);
		}
		return ResponseEntity
				.status(HttpStatus.FORBIDDEN)
				.body("Credenciales invalidas");
	}
	
}
