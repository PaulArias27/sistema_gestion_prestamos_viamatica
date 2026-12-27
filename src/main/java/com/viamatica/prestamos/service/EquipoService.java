package com.viamatica.prestamos.service;

import java.util.List;

import com.viamatica.prestamos.dto.request.EquipoRequest;
import com.viamatica.prestamos.dto.response.EquipoResponse;

public interface EquipoService {
	
	EquipoResponse guardar(EquipoRequest request);
	List<EquipoResponse> listarTodos();
	EquipoResponse buscarPorId(Integer id);
	EquipoResponse actualizar(Integer id, EquipoRequest request);
	void eliminar(Integer id);
	

}
