package com.example.frecuentes.utils;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;

import pruebas.Casa;
import pruebas.Persona;
import pruebas.Telefonos;

@Component
public class Util {
	
	public static String clean(String input) {
		String aux = null;
		if(input == null) {
			return aux;
		}
		aux = input;
		return aux.replace("\r", "")
				.replace("\n", "")
				.replaceAll("\\p{Cntrl}", "");
	}
	
	public static void main(String [] args) throws IllegalArgumentException, IllegalAccessException, NoSuchMethodException, SecurityException, InvocationTargetException {
		
		Persona persona = new Persona();
		persona.setNombre("Ivan");
		persona.setPaterno("Gabriel");
		persona.setMaterno("Nava");
		Telefonos telefono = new Telefonos();
		telefono.setCasa("5574834920");
		telefono.setMovil("4523092924");
		List<Telefonos> telefonos = new ArrayList<>();
		telefonos.add(telefono);
		persona.setTelefonos(telefonos);
		Casa casa = new Casa();
		casa.setCalle("Av Insurgentes Sur");
		casa.setColonia("Villa Olimpica");
		casa.setEstado("CDMX");
		persona.setCasa(casa);
		
		procesa(persona);
		
	}
	
	public static void procesa(Object obj) throws NoSuchMethodException, SecurityException, IllegalAccessException, InvocationTargetException {
		Field []fields = obj.getClass().getDeclaredFields();
		Object resultado;
		for(Field field : fields) {
			String name = "get" +
					field.getName().substring(0, 1).toUpperCase() +
					field.getName().substring(1);
			Method metodo = obj.getClass().getDeclaredMethod(name);
			resultado = metodo.invoke(obj);
			
			if(field.getType() == ArrayList.class || field.getType() == List.class) {
				List<?> campos = (List<?>)resultado;
				for(Object campo : campos) {
					for(Field aux : campo.getClass().getDeclaredFields()) {
						String lNombre = "get" +
								aux.getName().substring(0, 1).toUpperCase() +
								aux.getName().substring(1);
						Method m = campo.getClass().getDeclaredMethod(lNombre);
						resultado = m.invoke(campo);
						String setterName = "set" +
								aux.getName().substring(0, 1).toUpperCase() +
								aux.getName().substring(1);
						Method setter = campo.getClass().getDeclaredMethod(setterName, aux.getType());
						setter.invoke(campo, clean(resultado.toString()));
					}
				}
			}
			else if(field.getType() != String.class) {
				procesa(resultado);
			}
			else {
				String setterName = "set" +
						field.getName().substring(0, 1).toUpperCase() +
						field.getName().substring(1);
				Method setter = obj.getClass().getDeclaredMethod(setterName, field.getType());
				setter.invoke(obj, clean(resultado.toString()));
			}
		}
	}
	
}
