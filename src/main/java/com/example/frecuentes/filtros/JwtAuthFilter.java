package com.example.frecuentes.filtros;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.example.frecuentes.service.TokenService;
import com.example.frecuentes.service.impl.JwtServiceImpl;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtAuthFilter extends OncePerRequestFilter {
	
	@Autowired
	private JwtServiceImpl jwtService;
	
	@Autowired
	private TokenService tokenService;
	

	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		String authHeader = request.getHeader("Authorization");
		
		if(authHeader != null && authHeader.startsWith("Bearer ")) {
			String token = authHeader.substring(7);
			if(tokenService.isTokenValid(token) && !jwtService.isTokenExpired(token)) {
				String username = jwtService.extractUsername(token);
				UsernamePasswordAuthenticationToken aut = 
						new UsernamePasswordAuthenticationToken(username, null, List.of());
				SecurityContextHolder.getContext().setAuthentication(aut);
			}
//			if(jwtService.validarToken(token)) {
//				String username = jwtService.extractUsername(token);
//				
//				UsernamePasswordAuthenticationToken authtoken =
//						new UsernamePasswordAuthenticationToken(
//								new User(username, "", Collections.emptyList()),
//								null,
//								Collections.emptyList());
//				authtoken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
//				SecurityContextHolder.getContext().setAuthentication(authtoken);
//			}
		}
		filterChain.doFilter(request, response);
	}
	
}
