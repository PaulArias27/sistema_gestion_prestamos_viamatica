package com.viamatica.prestamos.mapper;

import org.springframework.stereotype.Component;

import com.viamatica.prestamos.dto.request.EquipoRequest;
import com.viamatica.prestamos.dto.response.EquipoResponse;
import com.viamatica.prestamos.entity.Equipo;

@Component
public class EquipoMapper {
	
	public Equipo toEntity(EquipoRequest request) {
		Equipo equipo = new Equipo();
		
		equipo.setCodigo(request.getCodigo());
		equipo.setNombre(request.getNombre());
		equipo.setTipo(request.getTipo());
		
		return equipo;
	}
	
	public EquipoResponse toResponse(Equipo equipo) {
		return new EquipoResponse(
				equipo.getId(),
				equipo.getCodigo(),
				equipo.getNombre(),
				equipo.getTipo()
				);
	}

}
