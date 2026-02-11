package com.example.frecuentes.aspectos;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

import com.example.frecuentes.utils.Util;

@Aspect
@Component
public class Aspecto {
	
	@Around("@annotation(com.example.frecuentes.anotaciones.Clean)")
	public Object  clean(ProceedingJoinPoint joinPoint) throws Throwable {
		
		Object []argumentos = joinPoint.getArgs();
		Util.procesa(argumentos[0]);
		return joinPoint.proceed();
	}
	
}
