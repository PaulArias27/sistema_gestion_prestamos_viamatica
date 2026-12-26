package com.viamatica.prestamos.mapper;

import org.springframework.stereotype.Component;

import com.viamatica.prestamos.dto.request.EmpleadoRequest;
import com.viamatica.prestamos.dto.response.EmpleadoResponse;
import com.viamatica.prestamos.entity.Empleado;

@Component
public class EmpleadoMapper {
	
	public Empleado toEntity(EmpleadoRequest request) {
		Empleado empleado = new Empleado();
		
		empleado.setNombre(request.getNombre());
		empleado.setEmail(request.getEmail());
		
		return empleado;
	}
	
	public EmpleadoResponse toResponse(Empleado empleado) {
		return new EmpleadoResponse(
				empleado.getId(),
				empleado.getNombre(),
				empleado.getEmail()
				);
	}
}
